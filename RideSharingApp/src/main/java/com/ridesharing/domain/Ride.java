package com.ridesharing.domain;

import com.ridesharing.model.Location;
import com.ridesharing.model.PaymentMethod;
import com.ridesharing.model.RideStatus;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a ride in the system.
 * Interview Tip: Shows aggregate root pattern, manages ride lifecycle.
 */
public class Ride {
    private final String rideId;
    private final Rider rider;
    private Driver driver;
    private final Location pickupLocation;
    private final Location dropoffLocation;
    private RideStatus status;
    private double estimatedFare;
    private double actualFare;
    private PaymentMethod paymentMethod;
    private LocalDateTime requestedAt;
    private LocalDateTime acceptedAt;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private String notes;
    private double distanceInKm;

    public Ride(String rideId, Rider rider, Location pickupLocation, Location dropoffLocation) {
        this.rideId = rideId;
        this.rider = rider;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.status = RideStatus.REQUESTED;
        this.requestedAt = LocalDateTime.now();
        this.distanceInKm = pickupLocation.calculateDistance(dropoffLocation);
        this.estimatedFare = calculateFare(distanceInKm);
    }

    public String getRideId() {
        return rideId;
    }

    public Rider getRider() {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public Location getPickupLocation() {
        return pickupLocation;
    }

    public Location getDropoffLocation() {
        return dropoffLocation;
    }

    public RideStatus getStatus() {
        return status;
    }

    public double getEstimatedFare() {
        return estimatedFare;
    }

    public double getActualFare() {
        return actualFare;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getDistanceInKm() {
        return distanceInKm;
    }

    /**
     * Accept ride by a driver.
     * Interview Tip: Shows state transition validation.
     */
    public void acceptRide(Driver driver) {
        if (status != RideStatus.REQUESTED) {
            throw new IllegalStateException("Can only accept rides in REQUESTED status");
        }
        if (driver == null || !driver.isAvailable()) {
            throw new IllegalArgumentException("Driver must be available");
        }
        this.driver = driver;
        this.status = RideStatus.ACCEPTED;
        this.acceptedAt = LocalDateTime.now();
    }

    /**
     * Start the ride.
     * Interview Tip: Shows validation and state management.
     */
    public void startRide() {
        if (status != RideStatus.ACCEPTED && status != RideStatus.ARRIVED) {
            throw new IllegalStateException("Ride must be ACCEPTED or ARRIVED to start");
        }
        this.status = RideStatus.IN_PROGRESS;
        this.startedAt = LocalDateTime.now();
    }

    /**
     * Mark driver as arrived at pickup location.
     */
    public void markDriverArrived() {
        if (status != RideStatus.ACCEPTED) {
            throw new IllegalStateException("Driver can only mark arrival if ride is ACCEPTED");
        }
        this.status = RideStatus.ARRIVED;
    }

    /**
     * Complete the ride.
     * Interview Tip: Shows complex state transition with payment calculation.
     */
    public void completeRide() {
        if (status != RideStatus.IN_PROGRESS) {
            throw new IllegalStateException("Ride must be IN_PROGRESS to complete");
        }
        this.status = RideStatus.COMPLETED;
        this.completedAt = LocalDateTime.now();
        this.actualFare = estimatedFare; // In real system, could be recalculated
    }

    /**
     * Cancel the ride.
     */
    public void cancelRide(String reason) {
        if (status == RideStatus.COMPLETED || status == RideStatus.CANCELLED) {
            throw new IllegalStateException("Cannot cancel completed or already cancelled rides");
        }
        this.status = RideStatus.CANCELLED;
        this.notes = reason;
    }

    /**
     * Calculate fare based on distance.
     * Interview Tip: Shows business logic encapsulation.
     * Formula: Base fare + (Distance * Rate per KM)
     */
    private double calculateFare(double distanceKm) {
        final double BASE_FARE = 5.0;
        final double RATE_PER_KM = 2.0;
        return BASE_FARE + (distanceKm * RATE_PER_KM);
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public LocalDateTime getAcceptedAt() {
        return acceptedAt;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public String getNotes() {
        return notes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ride ride = (Ride) o;
        return Objects.equals(rideId, ride.rideId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rideId);
    }

    @Override
    public String toString() {
        return "Ride{" +
                "rideId='" + rideId + '\'' +
                ", status=" + status +
                ", fare=" + estimatedFare +
                '}';
    }
}
