package com.ridesharing.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;

/**
 * Kafka configuration for event streaming.
 */
@Configuration
@EnableKafka
public class KafkaConfig {

    // Topic names as constants
    public static final String RIDE_REQUESTED_TOPIC = "ride-requested";
    public static final String RIDE_ACCEPTED_TOPIC = "ride-accepted";
    public static final String RIDE_COMPLETED_TOPIC = "ride-completed";
    public static final String RIDE_CANCELLED_TOPIC = "ride-cancelled";
    public static final String PAYMENT_PROCESSED_TOPIC = "payment-processed";
}
