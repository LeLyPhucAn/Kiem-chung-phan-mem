package com.aitasker.payment.controller;

import com.aitasker.common.response.ApiResponse;
import com.aitasker.payment.dto.*;
import com.aitasker.payment.entity.*;
import com.aitasker.payment.service.PaymentService;
import com.aitasker.security.userdetails.CustomUserDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * PaymentController — dùng SecurityContext pattern của Nguyễn Quốc Đạt.
 *
 * Cách lấy userId từ JWT:
 *   @AuthenticationPrincipal CustomUserDetails userDetails
 *   → userDetails.getUser().getId()
 *
 * CustomUserDetails được JwtFilter nạp vào SecurityContext sau khi xác thực token.
 * KHÔNG tự parse JWT thủ công trong Controller.
 */
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Tag(name = "Payment", description = "API quản lý thanh toán Escrow")
public class PaymentController {

    private final PaymentService paymentService;

    /**
     * Client nạp tiền vào Escrow cho một Project hoặc Milestone.
     * clientId lấy từ JWT qua SecurityContext — theo chuẩn Đạt (Bảo mật).
     */
    @PostMapping("/deposit")
    @PreAuthorize("hasRole('CLIENT')")
    @Operation(summary = "Nạp tiền vào Escrow", description = "Client nạp tiền giữ cho project/milestone")
    public ResponseEntity<ApiResponse<PaymentResponse>> deposit(
            @Valid @RequestBody DepositRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        Long clientId = userDetails.getUser().getId();
        Payment payment = paymentService.deposit(request, clientId);
        return ResponseEntity.ok(ApiResponse.success(PaymentResponse.from(payment)));
    }

    /**
     * Client giải ngân cho Expert sau khi Milestone được APPROVED.
     * clientId lấy từ JWT qua SecurityContext — theo chuẩn Đạt (Bảo mật).
     */
    @PutMapping("/release")
    @PreAuthorize("hasRole('CLIENT')")
    @Operation(summary = "Release tiền cho Expert", description = "Client giải ngân sau khi Milestone APPROVED")
    public ResponseEntity<ApiResponse<PaymentResponse>> release(
            @Valid @RequestBody ReleaseRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        Long clientId = userDetails.getUser().getId();
        Payment payment = paymentService.release(request, clientId);
        return ResponseEntity.ok(ApiResponse.success(PaymentResponse.from(payment)));
    }

    /**
     * Xem lịch sử giao dịch theo paymentId.
     * Không cần clientId — ai có quyền đều xem được.
     */
    @GetMapping("/transactions/{paymentId}")
    @Operation(summary = "Xem lịch sử giao dịch theo Payment")
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> getTransactions(
            @PathVariable Long paymentId
    ) {
        List<TransactionResponse> transactions = paymentService.getTransactionHistory(paymentId)
                .stream()
                .map(TransactionResponse::from)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(transactions));
    }

    @GetMapping("/transactions/me")
    @Operation(summary = "Xem lịch sử giao dịch của chính người dùng hiện tại")
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> getMyTransactions(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        List<TransactionResponse> transactions = paymentService.getMyTransactionHistory(userDetails.getUser().getId())
                .stream()
                .map(TransactionResponse::from)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(transactions));
    }

    @PutMapping("/{id}/refund")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Hoàn tiền một Payment", description = "Admin chủ động hoàn tiền ngoài luồng Dispute")
    public ResponseEntity<ApiResponse<PaymentResponse>> refund(
            @PathVariable Long id,
            @Valid @RequestBody RefundRequest request
    ) {
        Payment payment = paymentService.refund(id, request.getAmount(), request.getReason());
        return ResponseEntity.ok(ApiResponse.success(PaymentResponse.from(payment)));
    }
}