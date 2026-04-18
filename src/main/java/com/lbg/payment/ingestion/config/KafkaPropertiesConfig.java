package com.lbg.payment.ingestion.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "kafka")
@Getter
@Setter
public class KafkaPropertiesConfig {

    private String bootstrapServers;
    private Topics topics;
    private Retry retry;
    private Producer producer;

    @Getter
    @Setter
    public static class Topics {
        private String paymentsSubmitted;
        private String paymentsDlq;
        private String paymentsProcessed;
    }

    @Getter
    @Setter
    public static class Retry {
        private int maxAttempts;
        private int backoffMs;
    }

    @Getter
    @Setter
    public static class Producer {
        private String acks;
        private int retries;
        private int lingerMs;
        private String compressionType;
        private boolean enableIdempotence;
    }
}
