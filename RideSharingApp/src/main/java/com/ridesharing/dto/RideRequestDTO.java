package com.ridesharing.dto;

import com.ridesharing.model.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for ride request from client.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideRequestDTO {
    
    @NotNull(message = "Rider ID is required")
    private String riderId;

    @NotNull(message = "Pickup latitude is required")
    private Double pickupLatitude;

    @NotNull(message = "Pickup longitude is required")
    private Double pickupLongitude;

    @NotNull(message = "Dropoff latitude is required")
    private Double dropoffLatitude;

    @NotNull(message = "Dropoff longitude is required")
    private Double dropoffLongitude;

    private PaymentMethod paymentMethod;

    private String notes;
}
