package com.ridesharing.event;

import com.ridesharing.model.RideStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Event published when a ride is completed.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideCompletedEvent {
    
    private String rideId;
    private String riderId;
    private String driverId;
    private Double fare;
    private Double distanceInKm;
    private Double riderRating;
    private Double driverRating;
    private LocalDateTime completedAt;
}
