package com.ridesharing;

import com.ridesharing.domain.Driver;
import com.ridesharing.domain.Ride;
import com.ridesharing.domain.Rider;
import com.ridesharing.domain.Vehicle;
import com.ridesharing.model.Location;
import com.ridesharing.model.PaymentMethod;
import com.ridesharing.service.DriverService;
import com.ridesharing.service.PaymentService;
import com.ridesharing.service.RideService;
import com.ridesharing.service.UserService;
import com.ridesharing.util.IDGenerator;

import java.util.List;

/**
 * Main application class demonstrating the ride sharing system.
 * Interview Tip: Shows system composition and workflow orchestration.
 */
public class RideSharingApp {
    private UserService userService;
    private DriverService driverService;
    private RideService rideService;
    private PaymentService paymentService;

    public RideSharingApp() {
        this.userService = new UserService();
        this.driverService = new DriverService(userService);
        this.rideService = new RideService(driverService);
        this.paymentService = new PaymentService();
    }

    /**
     * Demo workflow showcasing the ride sharing system.
     */
    public void demonstrateRideFlow() {
        System.out.println("========== RIDE SHARING APP DEMO ==========\n");

        // 1. Register users
        System.out.println("1. Registering Users...");
        Rider rider = userService.registerRider("John Doe", "john@example.com", "555-0001");
        Driver driver = userService.registerDriver("Jane Smith", "jane@example.com", "555-0002");
        System.out.println("   Rider registered: " + rider.getName() + " (ID: " + rider.getUserId() + ")");
        System.out.println("   Driver registered: " + driver.getName() + " (ID: " + driver.getUserId() + ")\n");

        // 2. Add vehicle to driver
        System.out.println("2. Adding Vehicle to Driver...");
        Vehicle vehicle = new Vehicle(
                IDGenerator.generateVehicleID(),
                "ABC123",
                "Toyota",
                "Prius",
                2023,
                "Silver",
                4
        );
        driverService.registerVehicle(driver.getUserId(), vehicle);
        driverService.verifyVehicle(vehicle.getVehicleId());
        System.out.println("   Vehicle registered: " + vehicle + "\n");

        // 3. Driver goes online
        System.out.println("3. Driver Going Online...");
        Location driverLocation = new Location(40.7128, -74.0060); // NYC
        driverService.goOnline(driver.getUserId(), driverLocation);
        System.out.println("   Driver is now online at: " + driverLocation + "\n");

        // 4. Add wallet balance to rider
        System.out.println("4. Adding Wallet Balance to Rider...");
        rider.addToWallet(100.0);
        System.out.println("   Wallet balance: $" + rider.getWalletBalance() + "\n");

        // 5. Request a ride
        System.out.println("5. Requesting a Ride...");
        Location pickupLocation = new Location(40.7150, -74.0050);
        Location dropoffLocation = new Location(40.7580, -73.9855); // Times Square
        Ride ride = rideService.requestRide(rider, pickupLocation, dropoffLocation);
        System.out.println("   Ride requested: " + ride.getRideId());
        System.out.println("   From: " + pickupLocation + " To: " + dropoffLocation);
        System.out.println("   Distance: " + String.format("%.2f", ride.getDistanceInKm()) + " km");
        System.out.println("   Estimated fare: $" + String.format("%.2f", ride.getEstimatedFare()) + "\n");

        // 6. Find nearby drivers
        System.out.println("6. Finding Nearby Drivers...");
        List<Driver> nearbyDrivers = rideService.findNearbyDrivers(ride, 10.0);
        System.out.println("   Found " + nearbyDrivers.size() + " nearby drivers\n");

        // 7. Driver accepts ride
        System.out.println("7. Driver Accepting Ride...");
        rideService.acceptRide(ride.getRideId(), driver);
        System.out.println("   Ride accepted by: " + driver.getName() + "\n");

        // 8. Driver arrives at pickup
        System.out.println("8. Driver Arriving at Pickup Location...");
        rideService.markDriverArrived(ride.getRideId());
        System.out.println("   Driver arrived at pickup\n");

        // 9. Start ride
        System.out.println("9. Starting Ride...");
        rideService.startRide(ride.getRideId());
        System.out.println("   Ride in progress...\n");

        // 10. Set payment method
        System.out.println("10. Setting Payment Method...");
        ride.setPaymentMethod(PaymentMethod.DIGITAL_WALLET);
        System.out.println("   Payment method: " + PaymentMethod.DIGITAL_WALLET + "\n");

        // 11. Complete ride
        System.out.println("11. Completing Ride...");
        rideService.completeRide(ride.getRideId());
        System.out.println("    Ride completed!");
        System.out.println("    Final fare: $" + String.format("%.2f", ride.getActualFare()) + "\n");

        // 12. Process payment
        System.out.println("12. Processing Payment...");
        boolean paymentSuccess = paymentService.processPayment(ride);
        System.out.println("    Payment status: " + (paymentSuccess ? "SUCCESS" : "FAILED"));
        System.out.println("    Updated wallet balance: $" + rider.getWalletBalance() + "\n");

        // 13. Display stats
        System.out.println("13. System Statistics...");
        System.out.println("    Total users: " + userService.getTotalUsers());
        System.out.println("    Total rides: " + rideService.getTotalRides());
        System.out.println("    Total riders: " + userService.getAllRiders().size());
        System.out.println("    Total drivers: " + userService.getAllDrivers().size() + "\n");

        // 14. Display driver stats
        System.out.println("14. Driver Statistics...");
        System.out.println(driverService.getDriverStats(driver.getUserId()));
        System.out.println("\n========== DEMO COMPLETE ==========\n");
    }

    public static void main(String[] args) {
        RideSharingApp app = new RideSharingApp();
        app.demonstrateRideFlow();
    }
}
