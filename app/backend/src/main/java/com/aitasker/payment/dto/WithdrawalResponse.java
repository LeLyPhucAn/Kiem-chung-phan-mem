package com.aitasker.payment.dto;

import com.aitasker.payment.entity.Withdrawal;
import com.aitasker.payment.enums.WithdrawalStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WithdrawalResponse {
    private Long id;
    private Long expertId;
    private String expertName;
    private String expertEmail;
    private ExpertSummary expert;
    private BigDecimal amount;
    private WithdrawalStatus status;
    private LocalDateTime requestedAt;
    private LocalDateTime processedAt;
    private LocalDateTime createdAt;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ExpertSummary {
        private Long id;
        private String name;
        private String email;
    }

    public static WithdrawalResponse from(Withdrawal withdrawal) {
        if (withdrawal == null) {
            return null;
        }
        ExpertSummary expertSummary = null;
        Long expertId = null;
        String expertName = null;
        String expertEmail = null;
        if (withdrawal.getExpert() != null) {
            expertId = withdrawal.getExpert().getId();
            expertName = withdrawal.getExpert().getName();
            expertEmail = withdrawal.getExpert().getEmail();
            expertSummary = ExpertSummary.builder()
                    .id(expertId)
                    .name(expertName)
                    .email(expertEmail)
                    .build();
        }
        return WithdrawalResponse.builder()
                .id(withdrawal.getId())
                .expertId(expertId)
                .expertName(expertName)
                .expertEmail(expertEmail)
                .expert(expertSummary)
                .amount(withdrawal.getAmount())
                .status(withdrawal.getStatus())
                .requestedAt(withdrawal.getRequestedAt())
                .processedAt(withdrawal.getProcessedAt())
                .createdAt(withdrawal.getCreatedAt())
                .build();
    }
}
