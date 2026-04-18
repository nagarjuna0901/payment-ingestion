package com.lbg.payment.ingestion.service;

import com.lbg.payment.ingestion.dto.Account;
import com.lbg.payment.ingestion.dto.PaymentEvent;
import com.lbg.payment.ingestion.exception.AccountNotFoundException;
import com.lbg.payment.ingestion.exception.AccountSuspendedException;
import com.lbg.payment.ingestion.exception.KafkaPublishException;
import com.lbg.payment.ingestion.model.AccountStatus;
import com.lbg.payment.ingestion.model.PaymentRequest;
import com.lbg.payment.ingestion.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final AccountRepository repository;
    private final PaymentEventProducer producer;

    public String process(PaymentRequest request) {

        Account debit = repository.findByAccountId(request.getDebitAccountId())
                .orElseThrow(() -> new AccountNotFoundException("Debit not found"));

        Account credit = repository.findByAccountId(request.getCreditAccountId())
                .orElseThrow(() -> new AccountNotFoundException("Credit not found"));

        if ("SUSPENDED".equals(debit.getStatus()) ||
                "SUSPENDED".equals(credit.getStatus())) {

            throw new AccountSuspendedException("Account suspended");
        }

        PaymentEvent event = PaymentEvent.from(request);

        try {
            producer.publish(event);
        } catch (Exception ex) {
            throw new KafkaPublishException("Writing the data into databse", ex);
        }

        return event.getPaymentId();
    }
}