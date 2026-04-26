# Ride Sharing Application - Java Implementation

A comprehensive, interview-ready Java implementation of a ride-sharing system (similar to Uber/Lyft). This project demonstrates professional software design patterns, clean architecture, and SOLID principles.

## Project Structure

```
RideSharingApp/
├── src/main/java/com/ridesharing/
│   ├── model/                 # Enums and constants
│   │   ├── RideStatus.java
│   │   ├── UserRole.java
│   │   ├── PaymentMethod.java
│   │   └── Location.java      # Geographic location model
│   │
│   ├── domain/                # Core domain models
│   │   ├── User.java          # Base user class
│   │   ├── Rider.java         # Passenger implementation
│   │   ├── Driver.java        # Driver implementation
│   │   ├── Vehicle.java       # Vehicle information
│   │   └── Ride.java          # Ride aggregate root
│   │
│   ├── service/               # Business logic services
│   │   ├── UserService.java
│   │   ├── DriverService.java
│   │   ├── RideService.java
│   │   └── PaymentService.java
│   │
│   ├── exception/             # Custom exceptions
│   │   ├── RideSharingException.java
│   │   ├── RideNotFoundException.java
│   │   ├── UserNotFoundException.java
│   │   └── InvalidRideException.java
│   │
│   ├── util/                  # Utility classes
│   │   └── IDGenerator.java
│   │
│   └── RideSharingApp.java    # Main application & demo
│
├── DESIGN.md                  # Detailed design documentation
└── README.md                  # This file
```

## Features Implemented

### User Management
- ✅ User registration (Riders and Drivers)
- ✅ User profile management
- ✅ Rating system
- ✅ Account activation/deactivation

### Driver Features
- ✅ Vehicle registration and verification
- ✅ Online/offline status management
- ✅ Real-time location tracking
- ✅ Earnings tracking
- ✅ Performance statistics

### Rider Features
- ✅ Ride requests with pickup/dropoff
- ✅ Wallet balance management
- ✅ Ride history
- ✅ Multiple payment methods

### Ride Management
- ✅ Ride lifecycle management (requested → completed)
- ✅ State transitions with validation
- ✅ Distance calculation (Haversine formula)
- ✅ Fare calculation based on distance
- ✅ Ride cancellation

### Smart Matching
- ✅ Find nearby drivers within radius
- ✅ Sort drivers by proximity
- ✅ Filter by availability and rating

### Payment Processing
- ✅ Multiple payment methods support
- ✅ Wallet-based payments
- ✅ Card payments
- ✅ Refund handling

## Key Design Patterns

1. **Factory Pattern** - ID generation
2. **Strategy Pattern** - Payment processing
3. **Repository Pattern** - Data storage (HashMap-based)
4. **Inheritance & Polymorphism** - User hierarchy
5. **Exception Hierarchy** - Custom error handling
6. **Aggregate Root Pattern** - Ride as main entity

## How to Run

### Compile
```bash
javac -d bin src/main/java/com/ridesharing/**/*.java
```

### Run
```bash
java -cp bin com.ridesharing.RideSharingApp
```

### Expected Output
The application will demonstrate a complete ride flow:
1. User registration
2. Vehicle setup
3. Driver going online
4. Ride request
5. Driver matching
6. Ride acceptance and completion
7. Payment processing
8. Statistics display

## Example Usage

```java
// Create app and initialize services
RideSharingApp app = new RideSharingApp();

// Register users
Rider rider = userService.registerRider("John Doe", "john@example.com", "555-0001");
Driver driver = userService.registerDriver("Jane Smith", "jane@example.com", "555-0002");

// Register vehicle and go online
Vehicle vehicle = new Vehicle(...);
driverService.registerVehicle(driver.getUserId(), vehicle);
driverService.verifyVehicle(vehicle.getVehicleId());
driverService.goOnline(driver.getUserId(), new Location(40.7128, -74.0060));

// Request a ride
Location pickup = new Location(40.7150, -74.0050);
Location dropoff = new Location(40.7580, -73.9855);
Ride ride = rideService.requestRide(rider, pickup, dropoff);

// Find nearby drivers
List<Driver> nearbyDrivers = rideService.findNearbyDrivers(ride, 10.0);

// Complete ride flow
rideService.acceptRide(ride.getRideId(), driver);
rideService.markDriverArrived(ride.getRideId());
rideService.startRide(ride.getRideId());
rideService.completeRide(ride.getRideId());
paymentService.processPayment(ride);
```

## Interview Discussion Topics

### System Design
- How would you scale this to handle millions of users?
- What database technology would you choose and why?
- How would you implement real-time location tracking?
- How would you handle payment processing at scale?

### Concurrency
- How would you handle concurrent ride requests?
- Thread-safety mechanisms needed for this system?
- How to prevent double-booking of drivers?

### Performance
- Optimize driver matching algorithm?
- Index strategies for location-based queries?
- Caching strategies for frequently accessed data?

### Reliability
- How to handle payment failures?
- Retry logic for failed operations?
- Monitoring and alerting strategy?

### Features
- How to implement surge pricing?
- Support for scheduled rides?
- Multi-passenger ride sharing?
- Rating and review system?

## Extension Ideas

1. **Database Integration**: Replace HashMap with SQL/NoSQL database
2. **API Layer**: Add REST endpoints using Spring Boot
3. **Real-time Updates**: WebSocket support for live tracking
4. **Analytics**: Track metrics, generate reports
5. **Notifications**: Email/SMS notifications for ride status
6. **Authentication**: User login and JWT tokens
7. **Admin Dashboard**: System monitoring and management
8. **Testing**: Unit tests, integration tests, load tests

## Technologies & Concepts Demonstrated

- Object-Oriented Design (OOP)
- Design Patterns
- Exception Handling
- Collections Framework (HashMap, List)
- Stream API
- Lambda Expressions
- Time Complexity Analysis
- Geographic Calculations (Haversine)
- State Management
- Dependency Injection (Constructor)

## Learning Outcomes

After studying this code, you'll understand:
- How to design a complex system from scratch
- How to apply SOLID principles effectively
- How to use design patterns appropriately
- How to structure code for maintainability
- How to think about scalability
- How to communicate system architecture

## Code Quality

- ✅ Clean, readable code with meaningful names
- ✅ Comprehensive comments and documentation
- ✅ Proper exception handling
- ✅ Input validation
- ✅ SOLID principles compliance
- ✅ No code smells

## License

This is educational material for learning purposes.

## Contact & Questions

This implementation is designed for interview preparation and learning purposes. Feel free to:
- Modify and extend the code
- Add new features
- Optimize performance
- Create tests

Good luck with your interviews! 🚀
