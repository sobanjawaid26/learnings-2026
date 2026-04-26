# Quick Reference Card

## 🚀 Getting Started (Copy & Paste)

```bash
# 1. Start infrastructure
docker-compose up -d

# 2. Build application
mvn clean package -DskipTests

# 3. Run application
mvn spring-boot:run

# 4. Access API docs
# Open browser: http://localhost:8080/api/swagger-ui.html
```

## 🔌 Most Common API Calls

### Register Users
```bash
# Rider
curl -X POST http://localhost:8080/api/v1/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@ex.com","phoneNumber":"555-1","role":"RIDER"}'

# Driver
curl -X POST http://localhost:8080/api/v1/users/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Jane","email":"jane@ex.com","phoneNumber":"555-2","role":"DRIVER"}'
```

### Driver Operations
```bash
# Go online
curl -X POST "http://localhost:8080/api/v1/drivers/{driverId}/go-online?latitude=40.7128&longitude=-74.0060"

# Get available drivers
curl http://localhost:8080/api/v1/drivers/available

# Get nearby drivers
curl "http://localhost:8080/api/v1/drivers/nearby?latitude=40.7128&longitude=-74.0060&radiusInKm=5"
```

### Ride Operations
```bash
# Request ride
curl -X POST http://localhost:8080/api/v1/rides/request \
  -H "Content-Type: application/json" \
  -d '{"riderId":"RIDER_ID","pickupLatitude":40.7128,"pickupLongitude":-74.0060,"dropoffLatitude":40.7580,"dropoffLongitude":-73.9855}'

# Accept ride
curl -X POST "http://localhost:8080/api/v1/rides/{rideId}/accept?driverId=DRIVER_ID"

# Complete ride
curl -X POST http://localhost:8080/api/v1/rides/{rideId}/complete

# Get ongoing rides
curl http://localhost:8080/api/v1/rides/ongoing
```

## 📁 Important Directories

```
RideSharingApp/
├── src/main/java/com/ridesharing/
│   ├── controller/    ← REST endpoints go here
│   ├── service/       ← Business logic goes here
│   ├── repository/    ← Database queries go here
│   └── domain/        ← Data models (entities) here
└── src/main/resources/
    └── application.yml  ← Configuration here
```

## 🗄️ Database

### Connect to PostgreSQL
```bash
# From container
docker exec -it ridesharing-postgres psql -U ridesharing_user -d ridesharing

# View tables
\dt

# Query users
SELECT * FROM users;
```

### View Redis Cache
```bash
# Connect to Redis
docker exec -it ridesharing-redis redis-cli

# View all keys
KEYS *

# Get specific key
GET "ride:RIDE_12345"
```

## 🎯 Kafka Topics

```bash
# List topics
docker exec ridesharing-kafka kafka-topics \
  --list \
  --bootstrap-server localhost:9092

# View topic messages
docker exec ridesharing-kafka kafka-console-consumer \
  --bootstrap-server localhost:9092 \
  --topic ride-completed \
  --from-beginning
```

## 🧪 Testing

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=RideControllerTest

# Run with coverage
mvn test jacoco:report

# View coverage report
open target/site/jacoco/index.html
```

## 🐛 Common Issues & Fixes

### Port Already in Use
```bash
# Kill process on port 8080
lsof -i :8080
kill -9 <PID>

# Try different port
java -jar target/ridesharing-app-1.0.0.jar --server.port=8081
```

### PostgreSQL Won't Connect
```bash
# Check if running
docker-compose ps

# Check logs
docker-compose logs postgres

# Restart
docker-compose restart postgres
```

### Kafka Connection Error
```bash
# Check Kafka status
docker-compose logs kafka

# Restart Kafka
docker-compose restart kafka zookeeper
```

### Redis Not Responding
```bash
# Check Redis
docker exec ridesharing-redis redis-cli ping

# Restart
docker-compose restart redis
```

## 📊 Useful Links

- Swagger API: http://localhost:8080/api/swagger-ui.html
- Kafka UI: http://localhost:8081
- H2 Console (dev): http://localhost:8080/api/h2-console
- Docs: SETUP.md, ARCHITECTURE.md, INTERVIEW_TIPS.md

## 🔧 Configuration

### Development
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```

### Production
```bash
java -jar target/ridesharing-app-1.0.0.jar --spring.profiles.active=prod
```

### Custom Database
```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/custom_db
java -jar target/ridesharing-app-1.0.0.jar
```

## 📝 Code Structure Reminder

```
Controller
    ↓ (REST endpoint)
Service
    ↓ (business logic)
Repository
    ↓ (database query)
Database
    ↓ (data storage)
```

Each layer has one responsibility!

## 🎓 Next Learning Step

1. **Understand**: RideController.java
2. **Understand**: RideServiceDB.java
3. **Understand**: RideRepository.java
4. **Practice**: Modify an endpoint
5. **Practice**: Add a new endpoint
6. **Study**: RideEventPublisher.java
7. **Master**: Add your own feature

## 💡 Pro Tips

- Always use Swagger UI to test endpoints
- Check logs with `docker-compose logs -f service-name`
- Use Kafka UI (port 8081) to monitor events
- Cache keys stored in Redis as `entity:id:property`
- Transactions auto-managed by Spring @Transactional

## 🚀 Quick Deploy Commands

```bash
# Build Docker image
docker build -t ridesharing:latest .

# Run with custom network
docker run -p 8080:8080 \
  --network ridesharing-network \
  ridesharing:latest

# Push to registry
docker tag ridesharing:latest myregistry.azurecr.io/ridesharing:latest
docker push myregistry.azurecr.io/ridesharing:latest
```

## 📞 Documentation Quick Links

| Topic | File |
|-------|------|
| Setup Instructions | SETUP.md |
| System Architecture | ARCHITECTURE.md |
| Migration Details | SPRINGBOOT_MIGRATION.md |
| Interview Tips | INTERVIEW_TIPS.md |
| Implementation Status | IMPLEMENTATION_CHECKLIST.md |
| This Quick Ref | QUICK_REFERENCE.md |

## 🎯 Key Achievements

✅ Production-ready Spring Boot app
✅ REST API with 25+ endpoints
✅ PostgreSQL database
✅ Redis caching
✅ Kafka events
✅ Docker setup
✅ API documentation
✅ Ready to scale

**You're all set! Start with `docker-compose up -d` 🚀**
