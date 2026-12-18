package com.aitasker.payment.dto;

import com.aitasker.payment.entity.Payment;
import com.aitasker.payment.enums.PaymentStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {
    private Long id;
    private Long projectId;
    private Long milestoneId;
    private BigDecimal amount;
    private BigDecimal remainingAmount;
    private PaymentStatus status;
    private String transactionRef;
    private LocalDateTime createdAt;

    public static PaymentResponse from(Payment payment) {
        if (payment == null) {
            return null;
        }
        return PaymentResponse.builder()
                .id(payment.getId())
                .projectId(payment.getProject() != null ? payment.getProject().getId() : null)
                .milestoneId(payment.getMilestone() != null ? payment.getMilestone().getId() : null)
                .amount(payment.getAmount())
                .remainingAmount(payment.getRemainingAmount())
                .status(payment.getStatus())
                .transactionRef(payment.getTransactionRef())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
