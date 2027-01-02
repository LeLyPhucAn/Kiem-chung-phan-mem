package com.aitasker.websocket.config;

import com.aitasker.common.enums.UserStatus;
import com.aitasker.security.ProjectSecurityService;
import com.aitasker.security.jwt.JwtService;
import com.aitasker.security.userdetails.CustomUserDetails;
import com.aitasker.user.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageDeliveryException;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

import java.security.Principal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Bắt buộc client phải gửi JWT hợp lệ trong header STOMP "Authorization"
 * khi thực hiện CONNECT. Trước bản vá này, endpoint /ws được permitAll()
 * ở tầng HTTP (bắt buộc, vì bắt tay SockJS là HTTP thường) nhưng KHÔNG có
 * bước xác thực nào ở tầng STOMP -> bất kỳ ai cũng subscribe/publish được
 * vào các kênh chat mà không cần đăng nhập.
 *
 * Sau bản vá: CONNECT không có / sai JWT sẽ bị từ chối ngay, và Principal
 * của phiên WebSocket được gắn với user đã xác thực để dùng cho
 * SimpMessagingTemplate.convertAndSendToUser(...).
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class JwtHandshakeChannelInterceptor implements ChannelInterceptor {

    private static final String BEARER_PREFIX = "Bearer ";

    private static final Pattern PROJECT_TOPIC = Pattern.compile("/topic/projects/(\\d{1,18})");
    private static final Pattern USER_QUEUE = Pattern.compile("/user/queue/[A-Za-z0-9_-]+");
    private static final String APP_PREFIX = "/app/";

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final ProjectSecurityService projectSecurityService;
    private final TransactionTemplate transactionTemplate;

    @Override
    public Message<?> preSend(@NonNull Message<?> message, @NonNull MessageChannel channel) {
        StompHeaderAccessor accessor =
                MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

        if (accessor == null || accessor.getCommand() == null) {
            return message;
        }

        switch (accessor.getCommand()) {
            case CONNECT, STOMP -> authenticate(accessor);
            case SUBSCRIBE -> authorizeSubscribe(accessor);
            case SEND -> authorizeSend(accessor);
            default -> { }
        }

        return message;
    }

    private void authenticate(StompHeaderAccessor accessor) {
        String authHeader = accessor.getFirstNativeHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith(BEARER_PREFIX)) {
            log.warn("WebSocket CONNECT rejected: missing Authorization header");
            throw new org.springframework.messaging.simp.stomp.StompConversionException(
                    "Missing or invalid Authorization header");
        }

        String token = authHeader.substring(BEARER_PREFIX.length());

        try {
            String username = jwtService.extractUsername(token);
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            if (!jwtService.isTokenValid(token, userDetails)) {
                throw new org.springframework.messaging.simp.stomp.StompConversionException(
                        "Invalid or expired token");
            }

            if (!isActive(userDetails)) {
                throw new MessageDeliveryException("Account is not active");
            }

            accessor.setUser(new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities()));

        } catch (Exception ex) {
            log.warn("WebSocket CONNECT rejected: {}", ex.getMessage());
            throw new org.springframework.messaging.simp.stomp.StompConversionException(
                    "Authentication failed");
        }
    }

    private void authorizeSubscribe(StompHeaderAccessor accessor) {
        User user = requireActiveUser(accessor.getUser());
        String destination = accessor.getDestination();

        if (destination != null && USER_QUEUE.matcher(destination).matches()) {
            return;
        }

        Matcher projectTopic = PROJECT_TOPIC.matcher(destination == null ? "" : destination);
        if (!projectTopic.matches()) {
            log.warn("WebSocket SUBSCRIBE rejected: destination not allowed: {}", destination);
            throw new MessageDeliveryException("Subscription destination is not allowed");
        }

        Long projectId = Long.valueOf(projectTopic.group(1));
        transactionTemplate.executeWithoutResult(status ->
                projectSecurityService.checkCanAccessProject(projectId, user));
    }

    private void authorizeSend(StompHeaderAccessor accessor) {
        requireActiveUser(accessor.getUser());

        String destination = accessor.getDestination();
        if (destination == null || !destination.startsWith(APP_PREFIX)) {
            log.warn("WebSocket SEND rejected: destination not allowed: {}", destination);
            throw new MessageDeliveryException("Send destination is not allowed");
        }
    }

    private User requireActiveUser(Principal principal) {
        if (principal == null) {
            throw new MessageDeliveryException("Authentication required");
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(principal.getName());
        if (!isActive(userDetails)) {
            log.warn("WebSocket frame rejected: account is not active: {}", principal.getName());
            throw new MessageDeliveryException("Account is not active");
        }
        return ((CustomUserDetails) userDetails).getUser();
    }

    private boolean isActive(UserDetails userDetails) {
        return userDetails instanceof CustomUserDetails custom
                && custom.getUser().getStatus() == UserStatus.ACTIVE;
    }
}
