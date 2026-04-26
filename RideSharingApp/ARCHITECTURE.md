# System Architecture & Data Flow

## High-Level System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         CLIENT LAYER                            │
│                 (Mobile App / Web Interface)                    │
└────────────────────┬────────────────────────────────────────────┘
                     │ REST/WebSocket API
                     ↓
┌─────────────────────────────────────────────────────────────────┐
│                    API GATEWAY LAYER                            │
│            (Request routing & rate limiting)                    │
└────────────────────┬────────────────────────────────────────────┘
                     │
        ┌────────────┼────────────┐
        ↓            ↓            ↓
┌──────────────┐ ┌──────────────┐ ┌──────────────┐
│ User Service │ │ Ride Service │ │Payment Service│
└──────┬───────┘ └──────┬───────┘ └──────┬───────┘
       │                │                │
       └────────────────┼────────────────┘
                        ↓
        ┌───────────────────────────────┐
        │   BUSINESS LOGIC LAYER        │
        │  (Services & Domain Models)   │
        └───────────────┬───────────────┘
                        ↓
        ┌───────────────────────────────┐
        │    PERSISTENCE LAYER          │
        │  (Database / Cache)           │
        ├───────────────────────────────┤
        │ Users    │ Rides    │ Drivers │
        │ Vehicles │ Payments │ History │
        └───────────────────────────────┘
```

## Data Model & Relationships

```
┌─────────────────┐
│      USER       │
├─────────────────┤
│ - userId (PK)   │
│ - name          │
│ - email         │
│ - phoneNumber   │
│ - rating        │
│ - role (enum)   │
└─────┬───────────┘
      │ (inheritance)
      ├──────────────────┬──────────────────┐
      │                  │                  │
      ↓                  ↓                  ↓
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│    RIDER     │  │    DRIVER    │  │     ADMIN    │
├──────────────┤  ├──────────────┤  └──────────────┘
│ - rideHist   │  │ - vehicle    │
│ - wallet     │  │ - location   │
│ - payMethod  │  │ - available  │
└──────┬───────┘  │ - earnings   │
       │          └────────┬─────┘
       │                   │
       │          ┌────────┴────────┐
       │          ↓                 ↓
       │    ┌─────────────┐    ┌──────────────┐
       │    │  VEHICLE    │    │   LOCATION   │
       │    ├─────────────┤    ├──────────────┤
       │    │ - vehicleId │    │ - latitude   │
       │    │ - licensePl │    │ - longitude  │
       │    │ - verified  │    └──────────────┘
       │    └─────────────┘
       │
       └──────────────┬─────────────────┐
                      ↓                 ↓
            ┌────────────────┐  ┌─────────────┐
            │      RIDE      │  │  PAYMENT    │
            ├────────────────┤  ├─────────────┤
            │ - rideId       │  │ - rideId(FK)│
            │ - rider(FK)    │  │ - method    │
            │ - driver(FK)   │  │ - amount    │
            │ - pickup       │  │ - status    │
            │ - dropoff      │  │ - timestamp │
            │ - status       │  └─────────────┘
            │ - fare         │
            └────────────────┘
```

## Complete Ride Workflow

```
START
  ↓
[1] User Registration
    ├─ Rider registers (name, email, phone)
    ├─ Driver registers (name, email, phone)
    └─ Store in UserService
  ↓
[2] Driver Setup
    ├─ Add vehicle information
    ├─ Verify vehicle (admin task)
    └─ Driver goes online with location
  ↓
[3] Rider Requests Ride
    ├─ Select pickup location
    ├─ Select dropoff location
    ├─ RideService creates Ride object
    ├─ Status: REQUESTED
    └─ Calculate estimated fare
  ↓
[4] Find Nearby Drivers
    ├─ Filter: available = true
    ├─ Calculate distance to each driver
    ├─ Filter: within radius (e.g., 10 km)
    ├─ Sort: by distance (closest first)
    └─ Return ordered list
  ↓
[5] Offer to Driver
    ├─ Send notification to nearest drivers
    ├─ Driver sees ride details
    └─ Waiting for acceptance
  ↓
[6] Driver Accepts
    ├─ RideService.acceptRide()
    ├─ Status: ACCEPTED
    ├─ Set driver reference
    ├─ Notify rider: "Driver on the way"
    └─ Driver starts navigation to pickup
  ↓
[7] Driver Arrives
    ├─ RideService.markDriverArrived()
    ├─ Status: ARRIVED
    ├─ Notify rider: "Driver arrived"
    └─ Rider gets in vehicle
  ↓
[8] Start Ride
    ├─ RideService.startRide()
    ├─ Status: IN_PROGRESS
    ├─ Start location tracking
    └─ Display ETA to rider
  ↓
[9] Ride in Progress
    ├─ Real-time location updates
    ├─ Display live map
    ├─ Update estimated time
    └─ Handle emergencies (SOS button)
  ↓
[10] Destination Reached
    ├─ RideService.completeRide()
    ├─ Status: COMPLETED
    ├─ Calculate final distance
    ├─ Calculate actual fare
    └─ Stop location tracking
  ↓
[11] Set Payment Method
    ├─ Rider selects payment method
    ├─ Options: Wallet, Card, Cash, UPI
    └─ Set on Ride object
  ↓
[12] Process Payment
    ├─ PaymentService.processPayment()
    ├─ Switch on PaymentMethod:
    │  ├─ WALLET: Deduct from rider's balance
    │  ├─ CARD: Call payment gateway
    │  ├─ CASH: Mark as cash payment
    │  └─ UPI: Call UPI gateway
    └─ Update payment status
  ↓
[13] Complete Transaction
    ├─ Add ride to rider history
    ├─ Add ride to driver history
    ├─ Add earnings to driver
    ├─ Update driver statistics
    └─ Send receipt to both
  ↓
[14] Rate & Review
    ├─ Rider rates driver (1-5 stars)
    ├─ Driver rates rider (1-5 stars)
    ├─ Optional comments
    └─ Update both ratings
  ↓
[15] Notifications
    ├─ Send SMS/Email to rider
    ├─ Send SMS/Email to driver
    ├─ Update app notifications
    └─ Log event for analytics
  ↓
END
```

## Database Schema (Conceptual)

```sql
-- Users table
CREATE TABLE users (
    user_id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone_number VARCHAR(20),
    rating DECIMAL(2,1) DEFAULT 5.0,
    role ENUM('RIDER', 'DRIVER', 'ADMIN'),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP
);

-- Riders table (extends Users)
CREATE TABLE riders (
    rider_id VARCHAR(50) PRIMARY KEY REFERENCES users(user_id),
    wallet_balance DECIMAL(10,2) DEFAULT 0,
    preferred_payment_method VARCHAR(50),
    total_rides INT DEFAULT 0
);

-- Drivers table (extends Users)
CREATE TABLE drivers (
    driver_id VARCHAR(50) PRIMARY KEY REFERENCES users(user_id),
    vehicle_id VARCHAR(50) REFERENCES vehicles(vehicle_id),
    current_latitude DECIMAL(9,6),
    current_longitude DECIMAL(9,6),
    is_available BOOLEAN DEFAULT FALSE,
    total_earnings DECIMAL(12,2) DEFAULT 0,
    total_rides_completed INT DEFAULT 0,
    last_active_at TIMESTAMP
);

-- Vehicles table
CREATE TABLE vehicles (
    vehicle_id VARCHAR(50) PRIMARY KEY,
    driver_id VARCHAR(50) REFERENCES drivers(driver_id),
    license_plate VARCHAR(20),
    make VARCHAR(50),
    model VARCHAR(50),
    year INT,
    color VARCHAR(30),
    capacity INT,
    is_verified BOOLEAN DEFAULT FALSE,
    registered_at TIMESTAMP
);

-- Rides table
CREATE TABLE rides (
    ride_id VARCHAR(50) PRIMARY KEY,
    rider_id VARCHAR(50) REFERENCES riders(rider_id),
    driver_id VARCHAR(50) REFERENCES drivers(driver_id),
    pickup_latitude DECIMAL(9,6),
    pickup_longitude DECIMAL(9,6),
    dropoff_latitude DECIMAL(9,6),
    dropoff_longitude DECIMAL(9,6),
    status ENUM('REQUESTED', 'ACCEPTED', 'ARRIVED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED'),
    estimated_fare DECIMAL(8,2),
    actual_fare DECIMAL(8,2),
    distance_km DECIMAL(8,2),
    requested_at TIMESTAMP,
    accepted_at TIMESTAMP,
    started_at TIMESTAMP,
    completed_at TIMESTAMP,
    notes TEXT
);

-- Payments table
CREATE TABLE payments (
    payment_id VARCHAR(50) PRIMARY KEY,
    ride_id VARCHAR(50) REFERENCES rides(ride_id),
    amount DECIMAL(8,2),
    method ENUM('CREDIT_CARD', 'DEBIT_CARD', 'WALLET', 'CASH', 'UPI'),
    status ENUM('PENDING', 'COMPLETED', 'FAILED', 'REFUNDED'),
    processed_at TIMESTAMP
);

-- Ratings table
CREATE TABLE ratings (
    rating_id VARCHAR(50) PRIMARY KEY,
    ride_id VARCHAR(50) REFERENCES rides(ride_id),
    rater_id VARCHAR(50) REFERENCES users(user_id),
    ratee_id VARCHAR(50) REFERENCES users(user_id),
    rating_value INT CHECK (rating_value >= 1 AND rating_value <= 5),
    comments TEXT,
    created_at TIMESTAMP
);

-- Indexes for performance
CREATE INDEX idx_driver_location ON drivers(current_latitude, current_longitude);
CREATE INDEX idx_ride_status ON rides(status);
CREATE INDEX idx_ride_rider ON rides(rider_id);
CREATE INDEX idx_ride_driver ON rides(driver_id);
CREATE INDEX idx_payment_ride ON payments(ride_id);
```

## API Endpoints (Proposed REST)

```
-- User Management
POST   /api/v1/users/riders/register
POST   /api/v1/users/drivers/register
GET    /api/v1/users/{userId}
PUT    /api/v1/users/{userId}

-- Driver Operations
POST   /api/v1/drivers/{driverId}/vehicle
POST   /api/v1/drivers/{driverId}/go-online
POST   /api/v1/drivers/{driverId}/go-offline
PUT    /api/v1/drivers/{driverId}/location
GET    /api/v1/drivers/{driverId}/stats

-- Ride Operations
POST   /api/v1/rides/request
GET    /api/v1/rides/{rideId}
POST   /api/v1/rides/{rideId}/accept
POST   /api/v1/rides/{rideId}/start
POST   /api/v1/rides/{rideId}/complete
POST   /api/v1/rides/{rideId}/cancel
GET    /api/v1/rides/nearby?latitude=X&longitude=Y&radius=10

-- Payment
POST   /api/v1/payments/process
GET    /api/v1/payments/{paymentId}

-- Ratings
POST   /api/v1/ratings
GET    /api/v1/users/{userId}/ratings
```

## Performance Metrics

### Current Implementation (HashMap-based)
```
Operation          Time        Space
─────────────────────────────────────
User lookup        O(1)        O(n)
Ride creation      O(1)        O(m)
Find nearby        O(n)        O(n)
Driver matching    O(n*m)      O(n)
Payment process    O(1)        O(p)
```

### After Optimization (with DB)
```
Operation          Time          Space
────────────────────────────────────────
User lookup        O(log n)      O(n)
Ride creation      O(log m)      O(m)
Find nearby        O(log n)      O(n) [geo-index]
Driver matching    O(log n)      O(n) [geo-index]
Payment process    O(log p)      O(p)
```

---
This architecture diagram and schema provides a complete understanding of how the Ride Sharing system works at scale.
