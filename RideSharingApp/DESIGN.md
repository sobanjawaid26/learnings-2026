# Ride Sharing Application - High-Level Design

## Overview
This is a Java-based ride sharing application designed following SOLID principles and common design patterns. It demonstrates a professional-grade system architecture suitable for system design interviews.

## Architecture

### 1. **Layered Architecture**
```
┌─────────────────────────────────────┐
│    Application Layer (Main)         │
│  (RideSharingApp - Orchestration)   │
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│    Service Layer                    │
│ (RideService, DriverService, etc.)  │
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│    Domain Model Layer               │
│ (User, Rider, Driver, Ride, etc.)   │
└─────────────────────────────────────┘
```

### 2. **Core Components**

#### **Domain Models**
- **User**: Base class for all users in the system
- **Rider**: Extends User, represents passengers
- **Driver**: Extends User, represents drivers
- **Vehicle**: Information about driver's vehicle
- **Ride**: Represents a ride from pickup to dropoff
- **Location**: Geographic location with distance calculations

#### **Enums**
- **RideStatus**: REQUESTED → ACCEPTED → ARRIVED → IN_PROGRESS → COMPLETED/CANCELLED
- **UserRole**: RIDER, DRIVER, ADMIN
- **PaymentMethod**: CREDIT_CARD, DEBIT_CARD, DIGITAL_WALLET, CASH, UPI

#### **Services**
- **UserService**: User registration and management
- **DriverService**: Driver-specific operations
- **RideService**: Ride lifecycle management
- **PaymentService**: Payment processing

#### **Exception Handling**
- **RideSharingException**: Base exception
- **RideNotFoundException**: When ride doesn't exist
- **UserNotFoundException**: When user doesn't exist
- **InvalidRideException**: For invalid ride operations

#### **Utilities**
- **IDGenerator**: Generates unique IDs for entities

### 3. **Design Patterns Used**

#### **a) Factory Pattern**
- `IDGenerator` creates unique IDs
- Services create domain objects

#### **b) Strategy Pattern**
- `PaymentService` uses different payment processing strategies based on payment method

#### **c) Repository Pattern** (Simulated)
- Services maintain in-memory stores (HashMap)
- Can be replaced with database later

#### **d) Template Method Pattern**
- State transitions in Ride class

#### **e) Inheritance & Polymorphism**
- User hierarchy (User → Rider/Driver)

#### **f) Exception Hierarchy**
- Custom exception hierarchy for different error scenarios

### 4. **State Transitions**

#### **Ride Lifecycle**
```
REQUESTED → ACCEPTED → ARRIVED → IN_PROGRESS → COMPLETED
                ↓_____________________________↓
                           CANCELLED (at any stage)
```

#### **Driver Availability**
```
Offline (default) → Online (with active location)
```

### 5. **Key Algorithms**

#### **Distance Calculation**
Uses Haversine formula to calculate distance between two geographic coordinates:
```
distance = 2 * R * arcsin(sqrt(sin²(Δlat/2) + cos(lat1) * cos(lat2) * sin²(Δlon/2)))
where R = Earth's radius (6371 km)
```

#### **Fare Calculation**
```
Fare = Base Fare ($5.0) + (Distance in KM × Rate per KM ($2.0))
```

#### **Driver Matching**
```
1. Get all available drivers
2. Filter by radius (geographic proximity)
3. Sort by distance (closest first)
```

### 6. **Class Responsibilities**

| Class | Responsibility |
|-------|-----------------|
| User | Base user properties and methods |
| Rider | Ride history, wallet balance, payment methods |
| Driver | Vehicle info, location, earnings, availability |
| Ride | Ride lifecycle, state transitions, fare calculation |
| Location | Geographic calculations |
| RideService | Ride CRUD and lifecycle operations |
| DriverService | Driver-specific operations |
| UserService | User management (registration, lookup) |
| PaymentService | Payment processing |

### 7. **Data Flow Example: Complete Ride**

```
1. Rider requests ride
   └→ RideService.requestRide() creates Ride with REQUESTED status

2. System finds nearby drivers
   └→ RideService.findNearbyDrivers() returns sorted list

3. Driver accepts ride
   └→ Ride status: REQUESTED → ACCEPTED

4. Driver arrives at pickup
   └→ Ride status: ACCEPTED → ARRIVED

5. Ride starts
   └→ Ride status: ARRIVED → IN_PROGRESS

6. Ride completes
   └→ Ride status: IN_PROGRESS → COMPLETED
   └→ Update rider/driver history
   └→ Add earnings to driver

7. Process payment
   └→ PaymentService.processPayment() based on payment method
   └→ Deduct from rider's wallet or charge card
```

### 8. **Extension Points**

The design supports easy extension:

1. **New Payment Methods**: Add to PaymentMethod enum and PaymentService
2. **New User Types**: Extend User class (e.g., Admin)
3. **Rating System**: Add rating tables/calculations
4. **Database Persistence**: Replace HashMaps with database
5. **Real-time Notifications**: Add observer pattern
6. **Surge Pricing**: Enhance fare calculation algorithm
7. **Ride Sharing**: Support multiple passengers
8. **Schedule Rides**: Add scheduled ride support

### 9. **SOLID Principles Applied**

- **Single Responsibility**: Each class has one reason to change
- **Open/Closed**: Open for extension (enums), closed for modification (base classes)
- **Liskov Substitution**: Rider and Driver can be used wherever User is expected
- **Interface Segregation**: Services focus on specific domains
- **Dependency Inversion**: Services depend on abstractions (domain models)

## Usage Example

```java
// Initialize services
UserService userService = new UserService();
DriverService driverService = new DriverService(userService);
RideService rideService = new RideService(driverService);

// Register users
Rider rider = userService.registerRider("John", "john@example.com", "555-1234");
Driver driver = userService.registerDriver("Jane", "jane@example.com", "555-5678");

// Add vehicle and go online
Vehicle vehicle = new Vehicle(vehicleId, "ABC123", "Toyota", "Prius", 2023, "Silver", 4);
driverService.registerVehicle(driver.getUserId(), vehicle);
driverService.goOnline(driver.getUserId(), new Location(40.7128, -74.0060));

// Request ride
Location pickup = new Location(40.7150, -74.0050);
Location dropoff = new Location(40.7580, -73.9855);
Ride ride = rideService.requestRide(rider, pickup, dropoff);

// Find and accept
List<Driver> nearbyDrivers = rideService.findNearbyDrivers(ride, 10.0);
rideService.acceptRide(ride.getRideId(), driver);

// Complete ride
rideService.markDriverArrived(ride.getRideId());
rideService.startRide(ride.getRideId());
rideService.completeRide(ride.getRideId());
```

## Time Complexity Analysis

| Operation | Complexity | Notes |
|-----------|-----------|-------|
| Find nearby drivers | O(n) | Linear search through available drivers |
| Register user | O(1) | HashMap insertion |
| Get user | O(1) | HashMap lookup |
| Request ride | O(1) | Create new ride object |
| Complete ride | O(1) | Update status and records |

## Space Complexity
- O(n) for user storage (HashMap)
- O(m) for ride storage (HashMap)
- O(k) for vehicle storage (HashMap)

## Interview Discussion Points

1. **Scalability**: Discuss moving from HashMap to database (SQL/NoSQL)
2. **Real-time Features**: Add WebSocket support for live location tracking
3. **Concurrency**: Thread-safety for concurrent ride requests (use ConcurrentHashMap)
4. **Caching**: Add Redis for driver availability and location cache
5. **Message Queues**: Use RabbitMQ/Kafka for async operations
6. **Microservices**: Split into separate services (User, Ride, Payment, etc.)
7. **API Design**: REST endpoints for each service
8. **Testing**: Unit tests, integration tests, load testing
9. **Monitoring**: Logging and monitoring of ride metrics
