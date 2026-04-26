package com.ridesharing.model;

/**
 * Enum representing the different states of a ride throughout its lifecycle.
 * Interview Tip: Demonstrates state management pattern.
 */
public enum RideStatus {
    REQUESTED("Ride requested by passenger"),
    ACCEPTED("Driver accepted the ride"),
    ARRIVED("Driver arrived at pickup location"),
    IN_PROGRESS("Ride is in progress"),
    COMPLETED("Ride completed successfully"),
    CANCELLED("Ride was cancelled");

    private final String description;

    RideStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
