package com.aitasker.payment.dto;

import com.aitasker.payment.entity.Transaction;
import com.aitasker.payment.enums.TransactionType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionResponse {
    private Long id;
    private Long paymentId;
    private TransactionType type;
    private BigDecimal amount;
    private String description;
    private LocalDateTime createdAt;

    public static TransactionResponse from(Transaction transaction) {
        if (transaction == null) {
            return null;
        }
        return TransactionResponse.builder()
                .id(transaction.getId())
                .paymentId(transaction.getPayment() != null ? transaction.getPayment().getId() : null)
                .type(transaction.getType())
                .amount(transaction.getAmount())
                .description(transaction.getDescription())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}
