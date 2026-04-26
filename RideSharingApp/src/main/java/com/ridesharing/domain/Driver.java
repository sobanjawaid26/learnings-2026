package com.ridesharing.domain;

import com.ridesharing.model.Location;
import com.ridesharing.model.UserRole;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Driver in the system.
 * Interview Tip: Shows specialization and state management for driver availability.
 */
public class Driver extends User {
    private Vehicle vehicle;
    private Location currentLocation;
    private boolean isAvailable;
    private double totalEarnings;
    private List<String> completedRides;
    private int totalRidesCompleted;
    private LocalDateTime lastActiveAt;

    public Driver(String userId, String name, String email, String phoneNumber) {
        super(userId, name, email, phoneNumber, UserRole.DRIVER);
        this.isAvailable = false;
        this.totalEarnings = 0.0;
        this.completedRides = new ArrayList<>();
        this.totalRidesCompleted = 0;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void updateLocation(Location location) {
        this.currentLocation = location;
        this.lastActiveAt = LocalDateTime.now();
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void goOnline() {
        if (vehicle == null) {
            throw new IllegalStateException("Vehicle information required to go online");
        }
        this.isAvailable = true;
        this.lastActiveAt = LocalDateTime.now();
    }

    public void goOffline() {
        this.isAvailable = false;
    }

    public double getTotalEarnings() {
        return totalEarnings;
    }

    public void addEarnings(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.totalEarnings += amount;
    }

    public void addCompletedRide(String rideId) {
        completedRides.add(rideId);
        totalRidesCompleted++;
    }

    public List<String> getCompletedRides() {
        return new ArrayList<>(completedRides);
    }

    public int getTotalRidesCompleted() {
        return totalRidesCompleted;
    }

    public LocalDateTime getLastActiveAt() {
        return lastActiveAt;
    }

    public double getAverageEarningsPerRide() {
        return totalRidesCompleted > 0 ? totalEarnings / totalRidesCompleted : 0.0;
    }
}
