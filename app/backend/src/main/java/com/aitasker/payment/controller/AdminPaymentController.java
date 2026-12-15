package com.aitasker.payment.controller;

import com.aitasker.common.response.ApiResponse;
import com.aitasker.payment.dto.PaymentResponse;
import com.aitasker.payment.dto.TransactionResponse;
import com.aitasker.payment.dto.WithdrawalResponse;
import com.aitasker.payment.enums.WithdrawalStatus;
import com.aitasker.payment.repository.PaymentRepository;
import com.aitasker.payment.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/payments")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Payment", description = "Admin xem lịch sử giao dịch và duyệt withdrawal")
public class AdminPaymentController {

    private final PaymentService paymentService;
    private final EscrowService escrowService;
    private final PaymentRepository paymentRepository;

    @GetMapping("/transactions")
    @Operation(summary = "Admin xem tất cả Transaction (read-only)")
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> getAllTransactions() {
        List<TransactionResponse> list = paymentService.getAllTransactions()
                .stream()
                .map(TransactionResponse::from)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(list));
    }

    @GetMapping("/withdrawals")
    @Operation(summary = "Admin xem danh sách Withdrawal theo status")
    public ResponseEntity<ApiResponse<List<WithdrawalResponse>>> getWithdrawals(
            @RequestParam(defaultValue = "PENDING") WithdrawalStatus status
    ) {
        List<WithdrawalResponse> list = escrowService.getWithdrawalsByStatus(status)
                .stream()
                .map(WithdrawalResponse::from)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(list));
    }

    @GetMapping
    @Operation(summary = "Admin xem tất cả Payment")
    public ResponseEntity<ApiResponse<List<PaymentResponse>>> getAllPayments() {
        List<PaymentResponse> list = paymentRepository.findAll()
                .stream()
                .map(PaymentResponse::from)
                .toList();
        return ResponseEntity.ok(ApiResponse.success(list));
    }

    @PutMapping("/withdrawals/{id}/approve")
    @Operation(summary = "Admin duyệt Withdrawal")
    public ResponseEntity<ApiResponse<WithdrawalResponse>> approveWithdrawal(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(WithdrawalResponse.from(escrowService.approveWithdrawal(id))));
    }
}