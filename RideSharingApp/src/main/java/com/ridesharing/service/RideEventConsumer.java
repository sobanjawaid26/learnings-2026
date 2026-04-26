package com.ridesharing.service;

import com.ridesharing.config.KafkaConfig;
import com.ridesharing.event.RideCompletedEvent;
import com.ridesharing.event.RideRequestedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * Service for consuming ride events from Kafka.
 */
@Service
@Slf4j
public class RideEventConsumer {

    @KafkaListener(topics = KafkaConfig.RIDE_REQUESTED_TOPIC, groupId = "ridesharing-group")
    public void handleRideRequested(RideRequestedEvent event) {
        log.info("Consumed RideRequestedEvent for ride: {} from rider: {}", event.getRideId(), event.getRiderId());
        // Update analytics, send notifications, etc.
    }

    @KafkaListener(topics = KafkaConfig.RIDE_COMPLETED_TOPIC, groupId = "ridesharing-group")
    public void handleRideCompleted(RideCompletedEvent event) {
        log.info("Consumed RideCompletedEvent for ride: {} with fare: {}", event.getRideId(), event.getFare());
        // Update driver stats, send receipts, etc.
    }

    @KafkaListener(topics = KafkaConfig.RIDE_CANCELLED_TOPIC, groupId = "ridesharing-group")
    public void handleRideCancelled(String message) {
        log.info("Consumed RideCancelledEvent: {}", message);
        // Handle cancellation logic
    }

    @KafkaListener(topics = KafkaConfig.RIDE_ACCEPTED_TOPIC, groupId = "ridesharing-group")
    public void handleRideAccepted(String message) {
        log.info("Consumed RideAcceptedEvent: {}", message);
        // Update driver status, send notifications, etc.
    }
}
