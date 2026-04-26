# Ride Sharing Application - Complete Spring Boot Edition

A **production-ready** ride sharing application built with Spring Boot, showcasing enterprise-grade architecture, design patterns, and best practices.

## 📋 Features

### ✅ Core Functionality
- User registration (Riders & Drivers)
- Real-time ride requests and matching
- Driver location tracking
- Ride lifecycle management
- Multi-payment method support
- User ratings and reviews

### ✅ Enterprise Features
- **REST API** with Swagger documentation
- **PostgreSQL** database with JPA/Hibernate
- **Redis** caching for performance
- **Kafka** event streaming
- **Docker Compose** for infrastructure
- Request/response validation
- Exception handling
- Comprehensive logging
- Transaction management

### ✅ Interview-Ready
- Clean architecture (3-layer pattern)
- SOLID principles
- Design patterns (Factory, Strategy, etc.)
- Scalability considerations
- Performance optimization
- Monitoring capabilities

## 🏗️ Architecture

```
┌─────────────────────────────────────┐
│     REST API Layer                  │
│  (Controllers with Swagger)         │
├─────────────────────────────────────┤
│     Service Layer                   │
│  (Business Logic)                   │
├─────────────────────────────────────┤
│  ┌─────────────────┐  ┌────────────┐
│  │  Repositories   │  │   Redis    │
│  │  (Spring Data)  │  │   Cache    │
│  └────────┬────────┘  └────────────┘
├─────────────────────────────────────┤
│  PostgreSQL Database                │
├─────────────────────────────────────┤
│  Kafka Events                       │
└─────────────────────────────────────┘
```

## 📦 Tech Stack

| Component | Technology |
|-----------|------------|
| Framework | Spring Boot 3.1.5 |
| Database | PostgreSQL 15 |
| Caching | Redis 7 |
| Messaging | Kafka 7.5 |
| ORM | Hibernate/JPA |
| API Doc | Swagger/OpenAPI 3.0 |
| Build Tool | Maven 3.11 |
| Java | 17+ |

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- Docker & Docker Compose

### 1. Clone/Extract Project
```bash
cd RideSharingApp
```

### 2. Start Infrastructure
```bash
docker-compose up -d
```

Verify services:
```bash
docker-compose ps
```

### 3. Build Application
```bash
mvn clean package
```

### 4. Run Application
```bash
mvn spring-boot:run
```

Or:
```bash
java -jar target/ridesharing-app-1.0.0.jar
```

### 5. Access Application
- **API Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **Kafka UI**: http://localhost:8081
- **H2 Console** (dev only): http://localhost:8080/api/h2-console

## 📚 Project Structure

```
RideSharingApp/
├── pom.xml                           # Maven dependencies
├── docker-compose.yml                # Infrastructure
├── src/main/
│   ├── java/com/ridesharing/
│   │   ├── controller/               # REST endpoints
│   │   ├── service/                  # Business logic
│   │   ├── repository/               # Data access (Spring Data)
│   │   ├── domain/                   # JPA entities
│   │   ├── dto/                      # Request/response DTOs
│   │   ├── event/                    # Kafka events
│   │   ├── config/                   # Spring configs
│   │   ├── model/                    # Enums & value objects
│   │   ├── exception/                # Custom exceptions
│   │   ├── util/                     # Utilities
│   │   └── RideSharingApplication.java
│   └── resources/
│       └── application.yml           # Configuration
├── SETUP.md                          # Detailed setup guide
├── SPRINGBOOT_MIGRATION.md           # Spring Boot changes
└── Documentation/                    # Other docs
```

## 🔌 API Endpoints

### Rides
```bash
# Request a ride
POST /api/v1/rides/request
{
  "riderId": "USER_123",
  "pickupLatitude": 40.7128,
  "pickupLongitude": -74.0060,
  "dropoffLatitude": 40.7580,
  "dropoffLongitude": -73.9855,
  "paymentMethod": "DIGITAL_WALLET"
}

# Get ride details
GET /api/v1/rides/{rideId}

# Accept ride (driver)
POST /api/v1/rides/{rideId}/accept?driverId=DRIVER_456

# Complete ride
POST /api/v1/rides/{rideId}/complete
```

### Users
```bash
# Register user
POST /api/v1/users/register
{
  "name": "John Doe",
  "email": "john@example.com",
  "phoneNumber": "555-1234",
  "role": "RIDER"
}

# Get user
GET /api/v1/users/{userId}

# Update rating
PUT /api/v1/users/{userId}/rating?rating=4.5
```

### Drivers
```bash
# Driver goes online
POST /api/v1/drivers/{driverId}/go-online?latitude=40.7128&longitude=-74.0060

# Get nearby drivers
GET /api/v1/drivers/nearby?latitude=40.7128&longitude=-74.0060&radiusInKm=5

# Get driver stats
GET /api/v1/drivers/{driverId}/stats
```

See [SETUP.md](SETUP.md) for complete API reference.

## 💾 Database Schema

Auto-created tables:
- `users` - User base entity
- `riders` - Rider-specific data
- `drivers` - Driver-specific data  
- `vehicles` - Vehicle information
- `rides` - Ride records
- `payments` - Payment records
- `ratings` - User ratings

## 🔄 Event Flow (Kafka)

```
Ride Requested 
    ↓
[Kafka Topic: ride-requested]
    ↓
Riders notified, Driver matching begins
    ↓
Driver Accepted
    ↓
[Kafka Topic: ride-accepted]
    ↓
Notifications sent, Ride in progress
    ↓
Ride Completed
    ↓
[Kafka Topic: ride-completed]
    ↓
Payment processed, Statistics updated
```

## 🧪 Testing APIs

### Using cURL

```bash
# 1. Register a rider
RIDER_ID=$(curl -s -X POST http://localhost:8080/api/v1/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@ex.com","phoneNumber":"555-1","role":"RIDER"}' \
  | jq -r '.userId')

# 2. Register a driver
DRIVER_ID=$(curl -s -X POST http://localhost:8080/api/v1/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Jane","email":"jane@ex.com","phoneNumber":"555-2","role":"DRIVER"}' \
  | jq -r '.userId')

# 3. Driver goes online
curl -X POST http://localhost:8080/api/v1/drivers/$DRIVER_ID/go-online \
  -d "latitude=40.7128&longitude=-74.0060"

# 4. Request a ride
RIDE_ID=$(curl -s -X POST http://localhost:8080/api/v1/rides/request \
  -H "Content-Type: application/json" \
  -d "{\"riderId\":\"$RIDER_ID\",\"pickupLatitude\":40.7128,\"pickupLongitude\":-74.0060,\"dropoffLatitude\":40.7580,\"dropoffLongitude\":-73.9855}" \
  | jq -r '.rideId')

# 5. Accept ride
curl -X POST http://localhost:8080/api/v1/rides/$RIDE_ID/accept \
  -d "driverId=$DRIVER_ID"

# 6. Get ride details
curl http://localhost:8080/api/v1/rides/$RIDE_ID
```

### Using Swagger UI
1. Open http://localhost:8080/api/swagger-ui.html
2. Try out endpoints interactively
3. View request/response models

## 🔧 Configuration

### Development Profile (H2 Database)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```

### Production Profile
```bash
java -jar target/ridesharing-app-1.0.0.jar --spring.profiles.active=prod
```

### Custom Configuration
Create `.env` file:
```env
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/ridesharing
SPRING_DATASOURCE_USERNAME=ridesharing_user
SPRING_DATASOURCE_PASSWORD=ridesharing_password
SPRING_REDIS_HOST=localhost
SPRING_REDIS_PORT=6379
```

## 📊 Performance Optimization

### Caching Strategy
- **User data**: 30-minute TTL
- **Driver locations**: 5-minute TTL
- **Ride status**: 1-hour TTL
- **Available drivers**: Until update

### Database Indexes
```sql
CREATE INDEX idx_driver_location ON drivers(current_latitude, current_longitude);
CREATE INDEX idx_ride_status ON rides(status);
CREATE INDEX idx_ride_rider ON rides(rider_id);
CREATE INDEX idx_ride_driver ON rides(driver_id);
```

### Connection Pooling
```yaml
spring.datasource.hikari:
  maximum-pool-size: 20
  minimum-idle: 5
  connection-timeout: 30000
```

## 🐛 Troubleshooting

### PostgreSQL Connection Error
```bash
docker-compose logs postgres
# Or check if running:
docker ps | grep postgres
```

### Redis Connection Error
```bash
# Check Redis
redis-cli ping
# Should return: PONG
```

### Kafka Issues
```bash
# Check Kafka logs
docker-compose logs kafka

# List topics
docker exec ridesharing-kafka kafka-topics --list --bootstrap-server localhost:9092
```

See [SETUP.md](SETUP.md) for more troubleshooting.

## 📈 Scalability Features

✅ **Horizontal Scaling**
- Stateless services
- Shared database
- Distributed caching

✅ **High Performance**
- Connection pooling
- Query optimization
- Caching strategies

✅ **Reliability**
- Transaction management
- Error handling
- Event-driven architecture

✅ **Monitoring**
- Structured logging
- Spring Actuator metrics
- Performance tracking

## 🎓 Learning Path

1. **Day 1**: Setup and run application
2. **Day 2**: Explore API endpoints
3. **Day 3**: Study controller and service layers
4. **Day 4**: Review domain models and repositories
5. **Day 5**: Understand Kafka event flow
6. **Day 6**: Optimize and scale
7. **Day 7**: Interview practice

See [INTERVIEW_TIPS.md](INTERVIEW_TIPS.md) for interview preparation.

## 🔐 Security Considerations

Current implementation focuses on learning. For production:
- Add Spring Security with JWT
- Implement request rate limiting
- Add API key validation
- Enable HTTPS/TLS
- Add CORS configuration
- Implement audit logging

## 📋 Deployment Checklist

- [ ] All tests passing
- [ ] Environment variables configured
- [ ] Database backups setup
- [ ] Redis persistence enabled
- [ ] Kafka topic configuration
- [ ] Monitoring setup
- [ ] Logging aggregation
- [ ] Docker image built
- [ ] Docker registry push
- [ ] Kubernetes manifests ready

## 🤝 Contributing

This is an educational project. Feel free to:
- Add new features
- Improve performance
- Add test cases
- Fix bugs
- Suggest improvements

## 📝 License

MIT License - Free for learning and interview preparation

## 🚀 Next Steps

1. **Run the application** → See [SETUP.md](SETUP.md)
2. **Explore APIs** → Use Swagger at `/swagger-ui.html`
3. **Study code** → Read through controllers and services
4. **Practice interviews** → See [INTERVIEW_TIPS.md](INTERVIEW_TIPS.md)
5. **Enhance features** → Add your own functionality

## 📞 Support

For questions or issues:
1. Check [SETUP.md](SETUP.md) for setup help
2. Review [SPRINGBOOT_MIGRATION.md](SPRINGBOOT_MIGRATION.md) for Spring Boot changes
3. Check [DESIGN.md](DESIGN.md) for architectural details
4. Review [INTERVIEW_TIPS.md](INTERVIEW_TIPS.md) for concepts

---

**Happy Learning! 🎓** 

This project is designed to help you master system design, backend development, and ace your technical interviews. Start with the setup, explore the codebase, and practice explaining the architecture!
