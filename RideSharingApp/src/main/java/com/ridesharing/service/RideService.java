package com.ridesharing.service;

import com.ridesharing.domain.Driver;
import com.ridesharing.domain.Ride;
import com.ridesharing.domain.Rider;
import com.ridesharing.exception.InvalidRideException;
import com.ridesharing.exception.RideNotFoundException;
import com.ridesharing.model.Location;
import com.ridesharing.util.IDGenerator;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service layer for managing rides.
 * Interview Tip: Shows service pattern, encapsulates business logic.
 */
public class RideService {
    private final Map<String, Ride> rideStore;
    private final DriverService driverService;

    public RideService(DriverService driverService) {
        this.rideStore = new HashMap<>();
        this.driverService = driverService;
    }

    /**
     * Request a new ride.
     * Interview Tip: Shows factory pattern for creating objects.
     */
    public Ride requestRide(Rider rider, Location pickupLocation, Location dropoffLocation) {
        if (rider == null) {
            throw new InvalidRideException("Rider cannot be null");
        }
        if (!rider.isActive()) {
            throw new InvalidRideException("Rider account is inactive");
        }
        if (pickupLocation == null || dropoffLocation == null) {
            throw new InvalidRideException("Pickup and dropoff locations required");
        }

        String rideId = IDGenerator.generateRideID();
        Ride ride = new Ride(rideId, rider, pickupLocation, dropoffLocation);
        rideStore.put(rideId, ride);
        return ride;
    }

    /**
     * Find nearby drivers for a ride.
     * Interview Tip: Shows filtering logic and distance calculation.
     */
    public List<Driver> findNearbyDrivers(Ride ride, double radiusKm) {
        return driverService.getAvailableDrivers()
                .stream()
                .filter(driver -> {
                    if (driver.getCurrentLocation() == null) {
                        return false;
                    }
                    double distance = ride.getPickupLocation().calculateDistance(driver.getCurrentLocation());
                    return distance <= radiusKm;
                })
                .sorted(Comparator.comparingDouble(driver ->
                        ride.getPickupLocation().calculateDistance(driver.getCurrentLocation())))
                .collect(Collectors.toList());
    }

    /**
     * Accept a ride by a driver.
     */
    public void acceptRide(String rideId, Driver driver) {
        Ride ride = getRideById(rideId);
        ride.acceptRide(driver);
    }

    /**
     * Mark driver as arrived at pickup location.
     */
    public void markDriverArrived(String rideId) {
        Ride ride = getRideById(rideId);
        ride.markDriverArrived();
    }

    /**
     * Start a ride.
     */
    public void startRide(String rideId) {
        Ride ride = getRideById(rideId);
        ride.startRide();
    }

    /**
     * Complete a ride.
     */
    public void completeRide(String rideId) {
        Ride ride = getRideById(rideId);
        ride.completeRide();

        // Update rider and driver histories
        Rider rider = ride.getRider();
        Driver driver = ride.getDriver();
        
        rider.addRideToHistory(rideId);
        driver.addCompletedRide(rideId);
        driver.addEarnings(ride.getActualFare());
    }

    /**
     * Cancel a ride.
     */
    public void cancelRide(String rideId, String reason) {
        Ride ride = getRideById(rideId);
        ride.cancelRide(reason);
    }

    /**
     * Get a ride by ID.
     */
    public Ride getRideById(String rideId) {
        Ride ride = rideStore.get(rideId);
        if (ride == null) {
            throw new RideNotFoundException(rideId);
        }
        return ride;
    }

    /**
     * Get all rides for a rider.
     */
    public List<Ride> getRidesForRider(Rider rider) {
        return rideStore.values()
                .stream()
                .filter(ride -> ride.getRider().equals(rider))
                .collect(Collectors.toList());
    }

    /**
     * Get all rides for a driver.
     */
    public List<Ride> getRidesForDriver(Driver driver) {
        return rideStore.values()
                .stream()
                .filter(ride -> ride.getDriver() != null && ride.getDriver().equals(driver))
                .collect(Collectors.toList());
    }

    /**
     * Get ongoing rides.
     * Interview Tip: Shows filter operations on enums.
     */
    public List<Ride> getOngoingRides() {
        return rideStore.values()
                .stream()
                .filter(ride -> ride.getStatus().ordinal() >= 1 && ride.getStatus().ordinal() <= 4)
                .collect(Collectors.toList());
    }

    public int getTotalRides() {
        return rideStore.size();
    }
}
