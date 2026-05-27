# Docker Setup Guide for Flight Service

## Prerequisites
- Docker installed ([Download Docker](https://www.docker.com/products/docker-desktop))
- Docker Compose installed (included with Docker Desktop)

## Quick Start

### Option 1: Using Docker Compose (Recommended)

Start both Flight Service and MySQL database with a single command:

```bash
docker-compose up -d
```

This will:
- Build the Flight Service Docker image
- Start MySQL database service (port 3306)
- Start Flight Service application (port 8080)
- Wait for MySQL to be healthy before starting the app
- Create persistent data volume for MySQL

**View logs:**
```bash
docker-compose logs -f flight-service
```

**Stop services:**
```bash
docker-compose down
```

**Stop and remove all data (including MySQL):**
```bash
docker-compose down -v
```

---

### Option 2: Build and Run Docker Image Manually

#### 1. Build the Docker image:
```bash
docker build -t flight-service:latest .
```

#### 2. Ensure MySQL is running:
```bash
docker run -d \
  --name flight-db \
  -e MYSQL_ROOT_PASSWORD=root123 \
  -e MYSQL_DATABASE=flightService \
  -p 3306:3306 \
  mysql:8.0
```

#### 3. Run the Flight Service container:
```bash
docker run -d \
  --name flight-app \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://flight-db:3306/flightService \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=root123 \
  -e SPRING_JPA_HIBERNATE_DDL_AUTO=update \
  --link flight-db:mysql \
  flight-service:latest
```

---

## Access the Application

### REST API
- **Base URL**: `http://localhost:8080`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html` (if enabled)
- **API Docs**: `http://localhost:8080/v3/api-docs`

### Health Check
```bash
curl http://localhost:8080/actuator/health
```

### Sample API Endpoints
```bash
# Add a flight
curl -X POST http://localhost:8080/flight \
  -H "Content-Type: application/json" \
  -d '{
    "code": "AF001",
    "carrier": "Air France",
    "source": "New York",
    "destination": "Paris",
    "cost": 800
  }'

# Get all flights
curl http://localhost:8080/flight

# Get flight by code
curl http://localhost:8080/flight/AF001

# Get flights by carrier
curl http://localhost:8080/flight/carrier/Air%20France

# Get flights by route
curl "http://localhost:8080/flight/route?source=New%20York&destination=Paris"

# Get flights by price range
curl "http://localhost:8080/flight/price?minPrice=500&maxPrice=1000"

# Delete flight
curl -X DELETE http://localhost:8080/flight/AF001
```

---

## Docker Image Details

### Multi-Stage Build
- **Stage 1 (Builder)**: `eclipse-temurin:21-jdk-alpine` - Compiles source code with Maven
- **Stage 2 (Runtime)**: `eclipse-temurin:21-jre-alpine` - Runs the compiled JAR
- **Result**: Optimized image size (~400MB instead of 1GB+)

### Security Features
- ✅ Non-root user (`appuser`) running the application
- ✅ Minimal base image (Alpine Linux)
- ✅ Health checks enabled
- ✅ No unnecessary packages

### Environment Variables
```
SPRING_DATASOURCE_URL: Database connection URL
SPRING_DATASOURCE_USERNAME: Database username
SPRING_DATASOURCE_PASSWORD: Database password
SPRING_JPA_HIBERNATE_DDL_AUTO: Hibernate DDL strategy (create, update, validate, none)
```

---

## Troubleshooting

### Container won't start
```bash
# Check logs
docker logs flight-app

# Inspect container
docker inspect flight-app
```

### Database connection errors
```bash
# Check if MySQL is running
docker ps | grep mysql

# Test MySQL connection
docker exec flight-db mysql -u root -proot123 -e "SELECT 1"
```

### Port already in use
```bash
# Change port in docker-compose.yml or:
docker run -p 9080:8080 flight-service:latest
```

### Clean up all containers
```bash
docker-compose down -v
docker system prune
```

---

## Production Deployment

### For production environments:
1. Use environment-specific `.env` files
2. Enable HTTPS with certificates
3. Use secrets management for credentials
4. Increase JVM memory: `-e JAVA_OPTS="-Xmx512m -Xms256m"`
5. Use managed database services (AWS RDS, Azure Database, etc.)

### Build for specific platform:
```bash
docker buildx build --platform linux/amd64,linux/arm64 -t flight-service:latest .
```

---

## Testing the Application

Run tests inside the container:
```bash
docker run --rm flight-service:latest mvn test
```

---

For more info, check the main [HELP.md](./HELP.md) file.
