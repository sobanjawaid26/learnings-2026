# Running Ride Sharing Application

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker and Docker Compose
- PostgreSQL 15 (or use Docker)
- Redis 7 (or use Docker)
- Kafka 7.5 (or use Docker)

## Setup & Running

### Option 1: Using Docker Compose (Recommended)

#### Start all infrastructure services
```bash
docker-compose up -d
```

This will start:
- PostgreSQL on port 5432
- Redis on port 6379
- Kafka on port 9092
- Zookeeper on port 2181
- Kafka UI on port 8081

#### Check services are running
```bash
docker-compose ps
```

#### Stop services
```bash
docker-compose down
```

#### View logs
```bash
docker-compose logs -f postgres
docker-compose logs -f redis
docker-compose logs -f kafka
```

### Option 2: Manual Installation

#### PostgreSQL
```bash
# macOS
brew install postgresql
brew services start postgresql

# Linux (Ubuntu/Debian)
sudo apt-get install postgresql
sudo systemctl start postgresql

# Windows
# Download from https://www.postgresql.org/download/windows/
```

Create database and user:
```sql
CREATE DATABASE ridesharing;
CREATE USER ridesharing_user WITH PASSWORD 'ridesharing_password';
GRANT ALL PRIVILEGES ON DATABASE ridesharing TO ridesharing_user;
```

#### Redis
```bash
# macOS
brew install redis
brew services start redis

# Linux
sudo apt-get install redis-server
sudo systemctl start redis-server

# Windows
# Download from https://github.com/microsoftarchive/redis/releases
```

#### Kafka
```bash
# Download from https://kafka.apache.org/downloads

# Extract
tar -xzf kafka_2.13-3.5.0.tgz
cd kafka_2.13-3.5.0

# Start Zookeeper
bin/zookeeper-server-start.sh config/zookeeper.properties

# In another terminal, start Kafka
bin/kafka-server-start.sh config/server.properties
```

## Building the Application

```bash
# Build with Maven
mvn clean package

# Skip tests (faster)
mvn clean package -DskipTests
```

## Running the Application

### Development Mode
```bash
# Using Spring Boot Maven plugin
mvn spring-boot:run

# Or using Java
java -jar target/ridesharing-app-1.0.0.jar
```

### Production Mode
```bash
java -jar target/ridesharing-app-1.0.0.jar --spring.profiles.active=prod
```

The application will start on `http://localhost:8080/api`

## Accessing the Application

### Swagger UI (API Documentation)
```
http://localhost:8080/api/swagger-ui.html
```

### H2 Console (Development only)
```
http://localhost:8080/api/h2-console
```

### Kafka UI (if running via Docker Compose)
```
http://localhost:8081
```

## Example API Requests

### Register a Rider
```bash
curl -X POST http://localhost:8080/api/v1/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "phoneNumber": "555-1234",
    "role": "RIDER"
  }'
```

### Register a Driver
```bash
curl -X POST http://localhost:8080/api/v1/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Smith",
    "email": "jane@example.com",
    "phoneNumber": "555-5678",
    "role": "DRIVER"
  }'
```

### Request a Ride
```bash
curl -X POST http://localhost:8080/api/v1/rides/request \
  -H "Content-Type: application/json" \
  -d '{
    "riderId": "USER_1234",
    "pickupLatitude": 40.7128,
    "pickupLongitude": -74.0060,
    "dropoffLatitude": 40.7580,
    "dropoffLongitude": -73.9855,
    "paymentMethod": "DIGITAL_WALLET"
  }'
```

### Get Available Drivers
```bash
curl http://localhost:8080/api/v1/drivers/available
```

### Accept a Ride
```bash
curl -X POST http://localhost:8080/api/v1/rides/{rideId}/accept \
  -H "Content-Type: application/json" \
  -d 'driverId=DRIVER_5678'
```

## Testing

### Run Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=RideServiceTest
```

### Run with Coverage
```bash
mvn test jacoco:report
```

Coverage report: `target/site/jacoco/index.html`

## Troubleshooting

### PostgreSQL Connection Error
```
Error: could not connect to server: No such file or directory
```
**Solution**: Make sure PostgreSQL is running
```bash
# Check if running
psql -U ridesharing_user -d ridesharing -c "SELECT 1"

# If not, start it
docker run --name ridesharing-postgres -e POSTGRES_PASSWORD=password -d postgres
```

### Redis Connection Error
```
Error: Unable to connect to Redis
```
**Solution**: Make sure Redis is running
```bash
# Check if running
redis-cli ping
# Should return: PONG
```

### Kafka Connection Error
```
Error: Could not connect to Kafka broker
```
**Solution**: Make sure Kafka and Zookeeper are running
```bash
# Check Kafka
kafka-broker-api-versions.sh --bootstrap-server localhost:9092
```

### Port Already in Use
```bash
# Find process using port
lsof -i :8080
lsof -i :5432
lsof -i :6379
lsof -i :9092

# Kill process
kill -9 <PID>
```

## Profiles

### Development (H2 Database)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```

### Production
```bash
java -jar target/ridesharing-app-1.0.0.jar --spring.profiles.active=prod
```

## Monitoring

### View Logs
```bash
# All logs
tail -f logs/ridesharing.log

# Error logs only
tail -f logs/ridesharing.log | grep ERROR
```

### Health Check
```bash
curl http://localhost:8080/api/actuator/health
```

### Metrics
```bash
curl http://localhost:8080/api/actuator/metrics
```

## Performance Tuning

### Database Connection Pool
Modify `application.yml`:
```yaml
spring.datasource.hikari:
  maximum-pool-size: 20
  minimum-idle: 5
```

### Redis Cache
Increase Redis memory:
```bash
redis-cli CONFIG SET maxmemory 256mb
redis-cli CONFIG SET maxmemory-policy allkeys-lru
```

### Kafka Throughput
Increase producer/consumer batch size in `application.yml`:
```yaml
spring.kafka:
  producer:
    batch-size: 16384
    linger-ms: 10
```

## Next Steps

1. Read the API documentation at `/api/swagger-ui.html`
2. Check [INTERVIEW_TIPS.md](INTERVIEW_TIPS.md) for interview preparation
3. Review [ARCHITECTURE.md](ARCHITECTURE.md) for system design details
4. Explore controllers, services, and repositories to understand the codebase
5. Run test cases and modify for learning

Good luck! 🚀
