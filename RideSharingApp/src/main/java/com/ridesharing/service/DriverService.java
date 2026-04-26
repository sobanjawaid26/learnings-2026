package com.ridesharing.service;

import com.ridesharing.domain.Driver;
import com.ridesharing.domain.Vehicle;
import com.ridesharing.exception.UserNotFoundException;
import com.ridesharing.model.Location;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service for managing driver-specific operations.
 * Interview Tip: Shows specialized service for a specific domain entity.
 */
public class DriverService {
    private final UserService userService;
    private final Map<String, Vehicle> vehicleStore;

    public DriverService(UserService userService) {
        this.userService = userService;
        this.vehicleStore = new HashMap<>();
    }

    /**
     * Register a vehicle for a driver.
     */
    public void registerVehicle(String driverId, Vehicle vehicle) {
        Driver driver = (Driver) userService.getUserById(driverId);
        driver.setVehicle(vehicle);
        vehicleStore.put(vehicle.getVehicleId(), vehicle);
    }

    /**
     * Verify a vehicle.
     */
    public void verifyVehicle(String vehicleId) {
        Vehicle vehicle = vehicleStore.get(vehicleId);
        if (vehicle == null) {
            throw new RuntimeException("Vehicle not found");
        }
        vehicle.verify();
    }

    /**
     * Driver goes online.
     */
    public void goOnline(String driverId, Location location) {
        Driver driver = (Driver) userService.getUserById(driverId);
        driver.updateLocation(location);
        driver.goOnline();
    }

    /**
     * Driver goes offline.
     */
    public void goOffline(String driverId) {
        Driver driver = (Driver) userService.getUserById(driverId);
        driver.goOffline();
    }

    /**
     * Update driver location.
     */
    public void updateLocation(String driverId, Location location) {
        Driver driver = (Driver) userService.getUserById(driverId);
        if (!driver.isAvailable()) {
            throw new IllegalStateException("Driver is offline");
        }
        driver.updateLocation(location);
    }

    /**
     * Get all available drivers.
     */
    public List<Driver> getAvailableDrivers() {
        return userService.getAllDrivers()
                .stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }

    /**
     * Get drivers with rating above threshold.
     * Interview Tip: Shows filtering on calculated properties.
     */
    public List<Driver> getTopRatedDrivers(double minRating) {
        return userService.getAllDrivers()
                .stream()
                .filter(driver -> driver.getRating() >= minRating)
                .sorted(Comparator.comparingDouble(Driver::getRating).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Get driver statistics.
     */
    public String getDriverStats(String driverId) {
        Driver driver = (Driver) userService.getUserById(driverId);
        return String.format(
                "Driver: %s\nRating: %.2f\nTotal Rides: %d\nTotal Earnings: $%.2f\nAvg Earnings/Ride: $%.2f",
                driver.getName(),
                driver.getRating(),
                driver.getTotalRidesCompleted(),
                driver.getTotalEarnings(),
                driver.getAverageEarningsPerRide()
        );
    }
}
