package com.lbg.payment.ingestion.config;

import com.lbg.payment.ingestion.dto.PaymentEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerConfig {

    private final KafkaPropertiesConfig props;

    @Bean
    public ProducerFactory<String, PaymentEvent> producerFactory() {
        log.info("Creating Producer Factory");

        Map<String, Object> config = new HashMap<>();

        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, props.getBootstrapServers());

        config.put(ProducerConfig.ACKS_CONFIG, props.getProducer().getAcks());
        config.put(ProducerConfig.RETRIES_CONFIG, props.getProducer().getRetries());
        config.put(ProducerConfig.LINGER_MS_CONFIG, props.getProducer().getLingerMs());
        config.put(ProducerConfig.COMPRESSION_TYPE_CONFIG, props.getProducer().getCompressionType());
        config.put(ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, props.getProducer().isEnableIdempotence());

        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

        return new DefaultKafkaProducerFactory<>(config);
    }

    @Bean
    public KafkaTemplate<String, PaymentEvent> kafkaTemplate() {

        log.info("Creating Kafka Template");
        return new KafkaTemplate<>(producerFactory());
    }
}