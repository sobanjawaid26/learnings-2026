package com.ridesharing.dto;

import com.ridesharing.model.RideStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * DTO for ride response to client.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideResponseDTO {
    
    private String rideId;
    private String riderId;
    private String driverId;
    private Double pickupLatitude;
    private Double pickupLongitude;
    private Double dropoffLatitude;
    private Double dropoffLongitude;
    private RideStatus status;
    private Double estimatedFare;
    private Double actualFare;
    private Double distanceInKm;
    private LocalDateTime requestedAt;
    private LocalDateTime acceptedAt;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private String notes;
}
