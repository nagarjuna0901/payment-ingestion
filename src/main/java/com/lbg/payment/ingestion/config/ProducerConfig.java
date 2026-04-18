package com.lbg.payment.ingestion.config;

public class ProducerConfig {


    public static final String BOOTSTRAP_SERVERS_CONFIG = "bootstrap.servers";

    public static final String ACKS_CONFIG = "acks";

    public static final String RETRIES_CONFIG = "retries";

    public static final String LINGER_MS_CONFIG = "linger.ms";

    public static final String BATCH_SIZE_CONFIG = "batch.size";

    public static final String BUFFER_MEMORY_CONFIG = "buffer.memory";

    public static final String COMPRESSION_TYPE_CONFIG = "compression.type";

    public static final String KEY_SERIALIZER_CLASS_CONFIG = "key.serializer";

    public static final String VALUE_SERIALIZER_CLASS_CONFIG = "value.serializer";

    public static final String ENABLE_IDEMPOTENCE_CONFIG = "enable.idempotence";

    private ProducerConfig() {
        // prevents instantiation
    }

}
