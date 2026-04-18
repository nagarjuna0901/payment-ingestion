package com.lbg.payment.ingestion.controller;

import com.lbg.payment.ingestion.dto.Account;
import com.lbg.payment.ingestion.exception.AccountNotFoundException;
import com.lbg.payment.ingestion.model.PaymentRequest;
import com.lbg.payment.ingestion.repository.AccountRepository;
import com.lbg.payment.ingestion.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/api")
@Tag(name = "Payment Service", description = "APIs for payments and accounts")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final AccountRepository accountRepository;

    @PostMapping("/payments")
    @Operation(summary = "Create payment", description = "Validates accounts and publishes payment to Kafka")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Payment accepted"),
            @ApiResponse(responseCode = "404", description = "Account not found"),
            @ApiResponse(responseCode = "422", description = "Account suspended")
    })
    public ResponseEntity<?> createPayment(@Valid @RequestBody PaymentRequest request) {

        log.info("Received payment request | paymentId={} | debitAccount={} | creditAccount={}",
                request.getPaymentId(),
                request.getDebitAccountId(),
                request.getCreditAccountId());

        String paymentId = paymentService.process(request);

        log.info("Payment accepted for processing | paymentId={}", paymentId);
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(Map.of(
                        "status", 202,
                        "message", "Payment accepted for processing",
                        "paymentId", paymentId
                ));
    }

    @GetMapping("/accounts/{accountId}")
    @Operation(summary = "Get account by ID", description = "Fetch account details from H2 DB")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Account found"),
            @ApiResponse(responseCode = "404", description = "Account not found")
    })
    public ResponseEntity<?> getAccount(@PathVariable String accountId) {

        log.info("Fetching account details | accountId={}", accountId);

        Account account = accountRepository.findByAccountId(accountId)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found: " + accountId));

        log.info("Account fetched successfully | accountId={} | status={}",
                account.getAccountId(),
                account.getStatus());

        return ResponseEntity
                .ok()
                .body(account);
    }
}
