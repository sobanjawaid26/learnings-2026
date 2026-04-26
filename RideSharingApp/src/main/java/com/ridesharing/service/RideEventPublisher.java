package com.ridesharing.service;

import com.ridesharing.config.KafkaConfig;
import com.ridesharing.event.RideCompletedEvent;
import com.ridesharing.event.RideRequestedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Service for publishing ride events to Kafka.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class RideEventPublisher {
    
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishRideRequested(RideRequestedEvent event) {
        log.info("Publishing RideRequestedEvent for ride: {}", event.getRideId());
        kafkaTemplate.send(KafkaConfig.RIDE_REQUESTED_TOPIC, event.getRideId(), event);
    }

    public void publishRideCompleted(RideCompletedEvent event) {
        log.info("Publishing RideCompletedEvent for ride: {}", event.getRideId());
        kafkaTemplate.send(KafkaConfig.RIDE_COMPLETED_TOPIC, event.getRideId(), event);
    }

    public void publishRideCancelled(String rideId, String reason) {
        log.info("Publishing RideCancelledEvent for ride: {} with reason: {}", rideId, reason);
        kafkaTemplate.send(KafkaConfig.RIDE_CANCELLED_TOPIC, rideId, reason);
    }

    public void publishRideAccepted(String rideId, String driverId) {
        log.info("Publishing RideAcceptedEvent for ride: {} by driver: {}", rideId, driverId);
        kafkaTemplate.send(KafkaConfig.RIDE_ACCEPTED_TOPIC, rideId, driverId);
    }
}
