package com.ridesharing;

import com.ridesharing.domain.Driver;
import com.ridesharing.domain.Ride;
import com.ridesharing.domain.Rider;
import com.ridesharing.domain.Vehicle;
import com.ridesharing.exception.RideNotFoundException;
import com.ridesharing.exception.UserNotFoundException;
import com.ridesharing.model.Location;
import com.ridesharing.model.PaymentMethod;
import com.ridesharing.service.DriverService;
import com.ridesharing.service.PaymentService;
import com.ridesharing.service.RideService;
import com.ridesharing.service.UserService;
import com.ridesharing.util.IDGenerator;

/**
 * Test/Example class demonstrating various scenarios and edge cases.
 * Interview Tip: Shows comprehensive testing and error handling.
 */
public class RideSharingTestCases {
    
    public static void testUserRegistration() {
        System.out.println("TEST: User Registration");
        UserService userService = new UserService();
        
        Rider rider = userService.registerRider("Alice", "alice@example.com", "555-1111");
        System.out.println("✓ Rider registered: " + rider.getName());
        
        try {
            userService.getUserById(rider.getUserId());
            System.out.println("✓ User retrieval successful");
        } catch (UserNotFoundException e) {
            System.out.println("✗ Failed: " + e.getMessage());
        }
    }

    public static void testLocationAndDistance() {
        System.out.println("\nTEST: Location and Distance Calculation");
        
        // NYC coordinates
        Location loc1 = new Location(40.7128, -74.0060);
        Location loc2 = new Location(40.7580, -73.9855);
        
        double distance = loc1.calculateDistance(loc2);
        System.out.println("✓ Distance between locations: " + String.format("%.2f", distance) + " km");
    }

    public static void testRideLifecycle() {
        System.out.println("\nTEST: Ride Lifecycle");
        UserService userService = new UserService();
        DriverService driverService = new DriverService(userService);
        RideService rideService = new RideService(driverService);
        
        // Setup
        Rider rider = userService.registerRider("Bob", "bob@example.com", "555-2222");
        Driver driver = userService.registerDriver("Carol", "carol@example.com", "555-3333");
        
        Vehicle vehicle = new Vehicle(IDGenerator.generateVehicleID(), "XYZ789", "Honda", "Civic", 2023, "Blue", 5);
        driverService.registerVehicle(driver.getUserId(), vehicle);
        driverService.goOnline(driver.getUserId(), new Location(40.7128, -74.0060));
        
        // Request ride
        Location pickup = new Location(40.7128, -74.0060);
        Location dropoff = new Location(40.7580, -73.9855);
        Ride ride = rideService.requestRide(rider, pickup, dropoff);
        System.out.println("✓ Ride requested: " + ride.getRideId());
        System.out.println("  Status: " + ride.getStatus());
        System.out.println("  Fare: $" + String.format("%.2f", ride.getEstimatedFare()));
        
        // Accept ride
        rideService.acceptRide(ride.getRideId(), driver);
        System.out.println("✓ Ride accepted");
        System.out.println("  Status: " + ride.getStatus());
        
        // Driver arrives
        rideService.markDriverArrived(ride.getRideId());
        System.out.println("✓ Driver arrived");
        System.out.println("  Status: " + ride.getStatus());
        
        // Start ride
        rideService.startRide(ride.getRideId());
        System.out.println("✓ Ride started");
        System.out.println("  Status: " + ride.getStatus());
        
        // Complete ride
        rideService.completeRide(ride.getRideId());
        System.out.println("✓ Ride completed");
        System.out.println("  Status: " + ride.getStatus());
        System.out.println("  Driver earnings: $" + String.format("%.2f", driver.getTotalEarnings()));
    }

    public static void testNearbyDriverFinding() {
        System.out.println("\nTEST: Find Nearby Drivers");
        UserService userService = new UserService();
        DriverService driverService = new DriverService(userService);
        RideService rideService = new RideService(driverService);
        
        // Create multiple drivers at different locations
        Driver driver1 = userService.registerDriver("Driver1", "d1@example.com", "555-4444");
        Driver driver2 = userService.registerDriver("Driver2", "d2@example.com", "555-5555");
        Driver driver3 = userService.registerDriver("Driver3", "d3@example.com", "555-6666");
        
        for (Driver d : new Driver[]{driver1, driver2, driver3}) {
            Vehicle v = new Vehicle(IDGenerator.generateVehicleID(), "LIC" + d.getUserId().hashCode(), 
                    "Toyota", "Camry", 2023, "White", 4);
            driverService.registerVehicle(d.getUserId(), v);
        }
        
        // Put drivers at different locations
        driverService.goOnline(driver1.getUserId(), new Location(40.7100, -74.0080));
        driverService.goOnline(driver2.getUserId(), new Location(40.7200, -74.0000));
        driverService.goOnline(driver3.getUserId(), new Location(40.8000, -73.9000)); // Far away
        
        // Create ride request
        Rider rider = userService.registerRider("Dave", "dave@example.com", "555-7777");
        Location pickup = new Location(40.7128, -74.0060);
        Location dropoff = new Location(40.7580, -73.9855);
        Ride ride = rideService.requestRide(rider, pickup, dropoff);
        
        // Find nearby drivers
        java.util.List<Driver> nearby = rideService.findNearbyDrivers(ride, 10.0);
        System.out.println("✓ Found " + nearby.size() + " nearby drivers (within 10km)");
        for (Driver d : nearby) {
            double dist = pickup.calculateDistance(d.getCurrentLocation());
            System.out.println("  - " + d.getName() + ": " + String.format("%.2f", dist) + " km away");
        }
    }

    public static void testPaymentProcessing() {
        System.out.println("\nTEST: Payment Processing");
        UserService userService = new UserService();
        DriverService driverService = new DriverService(userService);
        RideService rideService = new RideService(driverService);
        PaymentService paymentService = new PaymentService();
        
        // Setup
        Rider rider = userService.registerRider("Eve", "eve@example.com", "555-8888");
        rider.addToWallet(50.0);
        
        Driver driver = userService.registerDriver("Frank", "frank@example.com", "555-9999");
        Vehicle vehicle = new Vehicle(IDGenerator.generateVehicleID(), "PAY123", "Uber", "X", 2023, "Black", 4);
        driverService.registerVehicle(driver.getUserId(), vehicle);
        driverService.goOnline(driver.getUserId(), new Location(40.7128, -74.0060));
        
        // Complete ride with payment
        Ride ride = rideService.requestRide(rider, new Location(40.7128, -74.0060), new Location(40.7580, -73.9855));
        rideService.acceptRide(ride.getRideId(), driver);
        rideService.markDriverArrived(ride.getRideId());
        rideService.startRide(ride.getRideId());
        rideService.completeRide(ride.getRideId());
        
        // Test wallet payment
        ride.setPaymentMethod(PaymentMethod.DIGITAL_WALLET);
        boolean success = paymentService.processPayment(ride);
        System.out.println("✓ Wallet payment: " + (success ? "SUCCESS" : "FAILED"));
        System.out.println("  Rider wallet balance: $" + rider.getWalletBalance());
    }

    public static void testErrorHandling() {
        System.out.println("\nTEST: Error Handling");
        UserService userService = new UserService();
        
        // Test 1: Non-existent user
        try {
            userService.getUserById("NON_EXISTENT_USER");
            System.out.println("✗ Should have thrown UserNotFoundException");
        } catch (UserNotFoundException e) {
            System.out.println("✓ UserNotFoundException caught: " + e.getMessage());
        }
        
        // Test 2: Invalid location
        try {
            new Location(100, 200); // Invalid coordinates
            System.out.println("✗ Should have thrown IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Location validation error: " + e.getMessage());
        }
        
        // Test 3: Invalid rating
        try {
            Rider rider = userService.registerRider("Test", "test@example.com", "555-0000");
            rider.updateRating(10.0); // Rating > 5.0
            System.out.println("✗ Should have thrown IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Rating validation error: " + e.getMessage());
        }
    }

    public static void testDriverStats() {
        System.out.println("\nTEST: Driver Statistics");
        UserService userService = new UserService();
        DriverService driverService = new DriverService(userService);
        RideService rideService = new RideService(driverService);
        
        // Create driver
        Driver driver = userService.registerDriver("Grace", "grace@example.com", "555-0011");
        Vehicle vehicle = new Vehicle(IDGenerator.generateVehicleID(), "STAT123", "Toyota", "Prius", 2023, "Green", 4);
        driverService.registerVehicle(driver.getUserId(), vehicle);
        driverService.goOnline(driver.getUserId(), new Location(40.7128, -74.0060));
        
        // Complete multiple rides
        for (int i = 0; i < 3; i++) {
            Rider rider = userService.registerRider("Rider" + i, "rider" + i + "@example.com", "555-" + i);
            Ride ride = rideService.requestRide(rider, 
                    new Location(40.7128, -74.0060), 
                    new Location(40.7580, -73.9855));
            rideService.acceptRide(ride.getRideId(), driver);
            rideService.markDriverArrived(ride.getRideId());
            rideService.startRide(ride.getRideId());
            rideService.completeRide(ride.getRideId());
        }
        
        System.out.println("✓ Driver Statistics:");
        System.out.println(driverService.getDriverStats(driver.getUserId()));
    }

    public static void main(String[] args) {
        System.out.println("========== RIDE SHARING APP TEST CASES ==========\n");
        
        testUserRegistration();
        testLocationAndDistance();
        testRideLifecycle();
        testNearbyDriverFinding();
        testPaymentProcessing();
        testErrorHandling();
        testDriverStats();
        
        System.out.println("\n========== ALL TESTS COMPLETED ==========\n");
    }
}
