package com.ridesharing.exception;

/**
 * Exception thrown when a ride is not found.
 */
public class RideNotFoundException extends RideSharingException {
    public RideNotFoundException(String rideId) {
        super("Ride not found: " + rideId, "RIDE_NOT_FOUND");
    }
}
