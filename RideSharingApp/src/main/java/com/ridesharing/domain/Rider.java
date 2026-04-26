package com.ridesharing.domain;

import com.ridesharing.model.UserRole;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Rider (Passenger) in the system.
 * Interview Tip: Shows specialization through inheritance.
 */
public class Rider extends User {
    private List<String> rideHistory;
    private double walletBalance;
    private String preferredPaymentMethod;

    public Rider(String userId, String name, String email, String phoneNumber) {
        super(userId, name, email, phoneNumber, UserRole.RIDER);
        this.rideHistory = new ArrayList<>();
        this.walletBalance = 0.0;
        this.preferredPaymentMethod = "CREDIT_CARD";
    }

    public List<String> getRideHistory() {
        return new ArrayList<>(rideHistory);
    }

    public void addRideToHistory(String rideId) {
        rideHistory.add(rideId);
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    public void addToWallet(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.walletBalance += amount;
    }

    public void deductFromWallet(double amount) {
        if (amount > walletBalance) {
            throw new IllegalArgumentException("Insufficient wallet balance");
        }
        this.walletBalance -= amount;
    }

    public String getPreferredPaymentMethod() {
        return preferredPaymentMethod;
    }

    public void setPreferredPaymentMethod(String method) {
        this.preferredPaymentMethod = method;
    }

    public int getTotalRides() {
        return rideHistory.size();
    }
}
