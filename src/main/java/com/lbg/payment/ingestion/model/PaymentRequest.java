package com.lbg.payment.ingestion.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@Schema(description = "Payment request payload")
public class PaymentRequest {

    @NotNull
    @Schema(example = "123e4567-e89b-12d3-a456-426614174000")
    private UUID paymentId;

    @NotBlank
    @Schema(example = "ACC1001")
    private String debitAccountId;

    @NotBlank
    @Schema(example = "ACC2002")
    private String creditAccountId;

    @NotNull
    @DecimalMin("0.01")
    @Schema(example = "1000.50")
    private BigDecimal amount;

    @NotBlank
    @Size(min = 3, max = 3)
    @Schema(example = "INR")
    private String currency;

    @Size(max = 35)
    @Schema(example = "Invoice-123")
    private String reference;

    @NotNull
    @PastOrPresent
    @Schema(example = "2026-04-18T10:15:30Z")
    private Instant timestamp;
}