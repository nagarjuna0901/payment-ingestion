package com.lbg.payment.ingestion.dto;

import com.lbg.payment.ingestion.model.PaymentRequest;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentEvent {

    private String paymentId;
    private String debitAccountId;
    private String creditAccountId;
    private BigDecimal amount;
    private String currency;
    private String reference;
    private Instant timestamp;
    private String status; // SUBMITTED

    public static PaymentEvent from(PaymentRequest req) {

        PaymentEvent event = new PaymentEvent();

        event.paymentId = req.getPaymentId().toString();
        event.debitAccountId = req.getDebitAccountId();
        event.creditAccountId = req.getCreditAccountId();
        event.amount = req.getAmount();
        event.currency = req.getCurrency();
        event.reference = req.getReference();
        event.timestamp = req.getTimestamp();
        event.status = "SUBMITTED";

        return event;
    }
}
