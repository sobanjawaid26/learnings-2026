package com.ridesharing.exception;

/**
 * Exception thrown for invalid ride operations.
 */
public class InvalidRideException extends RideSharingException {
    public InvalidRideException(String message) {
        super(message, "INVALID_RIDE");
    }
}
