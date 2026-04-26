package com.ridesharing.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Event published when a ride is requested.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideRequestedEvent {
    
    private String rideId;
    private String riderId;
    private Double pickupLatitude;
    private Double pickupLongitude;
    private Double dropoffLatitude;
    private Double dropoffLongitude;
    private Double estimatedFare;
    private LocalDateTime requestedAt;
}
