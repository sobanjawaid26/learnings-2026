package com.ridesharing.util;

import java.util.UUID;

/**
 * Utility class for generating unique IDs.
 * Interview Tip: Shows utility pattern for common operations.
 */
public class IDGenerator {
    
    /**
     * Generate a unique ID.
     */
    public static String generateID() {
        return UUID.randomUUID().toString();
    }

    /**
     * Generate a ride ID.
     */
    public static String generateRideID() {
        return "RIDE_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8);
    }

    /**
     * Generate a user ID.
     */
    public static String generateUserID() {
        return "USER_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8);
    }

    /**
     * Generate a vehicle ID.
     */
    public static String generateVehicleID() {
        return "VEHICLE_" + System.currentTimeMillis();
    }
}
