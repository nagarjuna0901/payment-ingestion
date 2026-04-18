package com.lbg.payment.ingestion.service;

import com.lbg.payment.ingestion.config.KafkaPropertiesConfig;
import com.lbg.payment.ingestion.dto.PaymentEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentEventProducer {

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;
    private final KafkaPropertiesConfig props;

    public void publish(PaymentEvent event) {
        kafkaTemplate
                .send(props.getTopics().getPaymentsSubmitted(),
                        event.getDebitAccountId(),
                        event)
                .whenComplete((result, ex) -> {

                    if (ex == null) {
                        log.info(" Sent: topic={}, partition={}, offset={}, paymentId={}",
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset(),
                                event.getPaymentId());
                        return;
                    }

                    log.error("Publish failed, sending to DLQ | paymentId={}",
                            event.getPaymentId(), ex);



                    sendToDlq(event, ex);
                });

    }

    public void sendToDlq(PaymentEvent event, Throwable reason) {

        kafkaTemplate
                .send(props.getTopics().getPaymentsDlq(),
                        event.getDebitAccountId(),
                        event)
                .whenComplete((result, ex) -> {

                    if (ex == null) {
                        log.warn("Payment event sent to DLQ | paymentId={}", event.getPaymentId());
                        return;
                    }

                    log.error("CRITICAL: DLQ publish failed | paymentId={}", event.getPaymentId(), ex);
                });
    }
}