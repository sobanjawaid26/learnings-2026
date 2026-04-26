package com.ridesharing.service;

import com.ridesharing.domain.Driver;
import com.ridesharing.domain.Rider;
import com.ridesharing.domain.User;
import com.ridesharing.exception.UserNotFoundException;
import com.ridesharing.util.IDGenerator;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service for managing users (Riders and Drivers).
 * Interview Tip: Shows polymorphism and collection management.
 */
public class UserService {
    private final Map<String, User> userStore;

    public UserService() {
        this.userStore = new HashMap<>();
    }

    /**
     * Register a new rider.
     */
    public Rider registerRider(String name, String email, String phoneNumber) {
        String userId = IDGenerator.generateUserID();
        Rider rider = new Rider(userId, name, email, phoneNumber);
        userStore.put(userId, rider);
        return rider;
    }

    /**
     * Register a new driver.
     */
    public Driver registerDriver(String name, String email, String phoneNumber) {
        String userId = IDGenerator.generateUserID();
        Driver driver = new Driver(userId, name, email, phoneNumber);
        userStore.put(userId, driver);
        return driver;
    }

    /**
     * Get user by ID.
     */
    public User getUserById(String userId) {
        User user = userStore.get(userId);
        if (user == null) {
            throw new UserNotFoundException(userId);
        }
        return user;
    }

    /**
     * Get user by email.
     */
    public Optional<User> getUserByEmail(String email) {
        return userStore.values()
                .stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst();
    }

    /**
     * Get all riders.
     */
    public List<Rider> getAllRiders() {
        return userStore.values()
                .stream()
                .filter(user -> user instanceof Rider)
                .map(user -> (Rider) user)
                .collect(Collectors.toList());
    }

    /**
     * Get all drivers.
     */
    public List<Driver> getAllDrivers() {
        return userStore.values()
                .stream()
                .filter(user -> user instanceof Driver)
                .map(user -> (Driver) user)
                .collect(Collectors.toList());
    }

    /**
     * Deactivate a user.
     */
    public void deactivateUser(String userId) {
        User user = getUserById(userId);
        user.deactivate();
    }

    /**
     * Activate a user.
     */
    public void activateUser(String userId) {
        User user = getUserById(userId);
        user.activate();
    }

    /**
     * Update user rating.
     */
    public void updateUserRating(String userId, double rating) {
        User user = getUserById(userId);
        user.updateRating(rating);
    }

    public int getTotalUsers() {
        return userStore.size();
    }
}
