package com.ridesharing.service;

import com.ridesharing.domain.Ride;
import com.ridesharing.model.PaymentMethod;

/**
 * Service for handling payments.
 * Interview Tip: Shows single responsibility principle - payment handling only.
 */
public class PaymentService {

    /**
     * Process payment for a ride.
     * Interview Tip: Shows strategy pattern for different payment methods.
     */
    public boolean processPayment(Ride ride) {
        if (ride.getPaymentMethod() == null) {
            throw new IllegalArgumentException("Payment method not set");
        }

        PaymentMethod method = ride.getPaymentMethod();
        double amount = ride.getActualFare();

        try {
            switch (method) {
                case CREDIT_CARD:
                    processCardPayment(amount);
                    break;
                case DEBIT_CARD:
                    processCardPayment(amount);
                    break;
                case DIGITAL_WALLET:
                    processWalletPayment(ride);
                    break;
                case CASH:
                    // Cash payment - no processing needed
                    break;
                case UPI:
                    processUPIPayment(amount);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown payment method");
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Process card payment (credit or debit).
     */
    private void processCardPayment(double amount) {
        // Simulate payment gateway call
        System.out.println("Processing card payment: $" + amount);
    }

    /**
     * Process wallet payment.
     */
    private void processWalletPayment(Ride ride) {
        ride.getRider().deductFromWallet(ride.getActualFare());
        System.out.println("Wallet payment processed: $" + ride.getActualFare());
    }

    /**
     * Process UPI payment.
     */
    private void processUPIPayment(double amount) {
        // Simulate UPI payment gateway
        System.out.println("Processing UPI payment: $" + amount);
    }

    /**
     * Process refund for a cancelled ride.
     */
    public void processRefund(Ride ride) {
        if (ride.getPaymentMethod() == PaymentMethod.DIGITAL_WALLET) {
            ride.getRider().addToWallet(ride.getActualFare());
        }
        System.out.println("Refund processed for ride: " + ride.getRideId());
    }
}
