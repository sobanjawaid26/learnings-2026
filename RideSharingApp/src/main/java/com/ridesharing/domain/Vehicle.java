package com.ridesharing.domain;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a vehicle owned by a driver.
 * Interview Tip: Shows value object pattern for vehicle information.
 */
public class Vehicle {
    private final String vehicleId;
    private String licensePlate;
    private String make;
    private String model;
    private int year;
    private String color;
    private int capacity;
    private boolean isVerified;
    private LocalDateTime registeredAt;

    public Vehicle(String vehicleId, String licensePlate, String make, String model,
                   int year, String color, int capacity) {
        this.vehicleId = vehicleId;
        this.licensePlate = licensePlate;
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
        this.capacity = capacity;
        this.isVerified = false;
        this.registeredAt = LocalDateTime.now();
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getColor() {
        return color;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public void verify() {
        this.isVerified = true;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(vehicleId, vehicle.vehicleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleId);
    }

    @Override
    public String toString() {
        return make + " " + model + " (" + year + ") - " + licensePlate;
    }
}
