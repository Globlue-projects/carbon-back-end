# Quick Start Guide - Nexa Carbon MRV Engine

This document provides quick instructions for getting the MRV Engine running locally.

## Prerequisites

- Java 21 LTS
- Maven 3.9+
- Docker & Docker Compose
- Git (optional)

## Project Structure

```
nexa-carbon-mrv/
├── pom.xml                    # Parent BOM with dependency management
├── mrv-domain/               # Pure domain layer (entities, value objects, events, exceptions)
├── mrv-application/          # Use cases and port interfaces
├── mrv-infrastructure/       # Adapters (JPA, Kafka, S3, Web3j, Redis)
├── mrv-api/                  # REST controllers, DTOs, OpenAPI
├── mrv-security/             # Keycloak OAuth2/OIDC, RBAC, JWT
├── mrv-common/               # Shared utilities (HashUtil, DateUtil, constants)
├── mrv-boot/                 # Spring Boot main application
├── docker/                   # Docker & docker-compose configurations
├── README.md                 # Full documentation
└── Dockerfile                # Multi-stage build
```

## Step 1: Start Infrastructure Services

Start all required services (PostgreSQL, Kafka, Redis, Keycloak, LocalStack S3):

```bash
cd docker
docker-compose -f docker-compose.yml -f docker-compose.dev.yml up -d
```

Wait for all services to become healthy (1-2 minutes):

```bash
docker-compose -f docker-compose.yml -f docker-compose.dev.yml ps
```

All services should show `healthy` or `running` status.

### Service Endpoints

| Service | URL |
|---------|-----|
| Application | http://localhost:8080 |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| Keycloak Admin | http://localhost:8080/admin |
| PostgreSQL | localhost:5432 |
| Kafka UI | http://localhost:8081 |
| PgAdmin | http://localhost:5050 |
| Redis Commander | http://localhost:8082 |

## Step 2: Build the Project

```bash
mvn clean package -DskipTests
```

This builds all modules in the correct dependency order:
1. mrv-domain
2. mrv-application
3. mrv-common
4. mrv-infrastructure
5. mrv-api
6. mrv-security
7. mrv-boot

## Step 3: Run the Application

### Option A: Maven

```bash
mvn -f mrv-boot/pom.xml spring-boot:run
```

### Option B: Java JAR

```bash
java -jar mrv-boot/target/mrv-boot-1.0.0-SNAPSHOT.jar
```

### Option C: Docker

```bash
docker build -t nexa-carbon-mrv:latest .
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/nexa_carbon_mrv \
  -e SPRING_KAFKA_BOOTSTRAP_SERVERS=host.docker.internal:9092 \
  -e SPRING_REDIS_HOST=host.docker.internal \
  nexa-carbon-mrv:latest
```

Application starts at: **http://localhost:8080**

## Step 4: Verify Installation

### Health Check

```bash
curl http://localhost:8080/actuator/health
```

Expected response:
```json
{
  "status": "UP"
}
```

### API Documentation

Open browser: **http://localhost:8080/swagger-ui.html**

## Default Users

Authenticate with these credentials (password: `password123`):

- **Gerador** (Plant Operator): `gerador-user`
- **VVB** (Verifier): `vvb-user`
- **Comprador** (Buyer): `comprador-user`
- **Admin**: `admin-user`

## Test API Calls

### 1. Register an Asset

```bash
curl -X POST http://localhost:8080/api/v1/assets \
  -H "Content-Type: application/json" \
  -d '{
    "assetCode": "SOLAR-001",
    "name": "Solar Farm Alpha",
    "assetType": "SOLAR",
    "methodology": "ACM0002",
    "location": "São Paulo, Brazil",
    "capacityKwh": 500000.0,
    "status": "ACTIVE",
    "organizationId": "ORG-001"
  }'
```

### 2. Ingest IoT Data

```bash
curl -X POST http://localhost:8080/api/v1/iot-data \
  -H "Content-Type: application/json" \
  -d '{
    "assetId": "SOLAR-001",
    "timestamp": 1710420000000,
    "energyProduced": 125.5,
    "temperature": 28.3,
    "humidity": 65.2,
    "irradiance": 850.0
  }'
```

### 3. Submit MRV Report

```bash
curl -X POST http://localhost:8080/api/v1/mrv-reports \
  -H "Content-Type: application/json" \
  -d '{
    "reportCode": "RPT-2024-001",
    "assetId": "SOLAR-001",
    "methodology": "ACM0002",
    "periodStart": 1704067200000,
    "periodEnd": 1711929600000,
    "totalEmissionsAvoided": 15000.0,
    "totalEnergyProduced": 450000.0,
    "generatorId": "GEN-001"
  }'
```

## Database Access

### Using psql

```bash
psql -h localhost -U nexa_user -d nexa_carbon_mrv
```

Password: `nexa_password`

### Using PgAdmin (GUI)

1. Open http://localhost:5050
2. Login: admin@example.com / admin
3. Add server:
   - Host: postgres
   - Port: 5432
   - Username: nexa_user
   - Password: nexa_password

## Kafka Topic Monitoring

### Using Kafka UI

Open: **http://localhost:8081**

Topics automatically created:
- `mrv.data.raw` - Raw IoT data
- `mrv.emissions.calculated` - Calculated emissions
- `mrv.report.submitted` - Submitted reports
- `mrv.report.verified` - Verified reports
- `mrv.alert.data_failure` - Data integrity alerts

## Logs

### Application Logs

```bash
tail -f logs/mrv.log
```

### Docker Logs

```bash
docker logs nexa-mrv-app -f
```

### Specific Module Logs

```bash
grep "mrv-infrastructure" logs/mrv.log
```

## Common Issues

### Port Already in Use

Change port in `mrv-boot/src/main/resources/application-dev.yml`:

```yaml
server:
  port: 8081  # Changed from 8080
```

### Database Connection Failed

Verify PostgreSQL is running:

```bash
docker exec nexa-postgres psql -U nexa_user -d nexa_carbon_mrv -c "SELECT 1"
```

### Keycloak Not Ready

Wait for Keycloak health check to pass:

```bash
docker logs nexa-keycloak | grep "Keycloak.*started"
```

## Development Workflow

### Make Changes

1. Edit code in IDE (IntelliJ, VS Code, Eclipse)
2. Changes automatically compile if using IDE

### Rebuild Locally

```bash
mvn clean compile
```

### Run Tests

```bash
mvn test
```

### Integration Tests with Testcontainers

```bash
mvn verify
```

## Architecture Overview

### Hexagonal Architecture (Ports & Adapters)

```
┌─────────────────────────────────────────┐
│       REST API (Controllers)            │
│   AssetController, CreditController...  │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│    Application Layer (Use Cases)        │
│  Orchestrates domain and infrastructure │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│         Domain Layer (Core Logic)       │
│  Entities, Value Objects, Events, Rules │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│    Infrastructure (Adapters)            │
│  JPA, Kafka, S3, Web3j, Redis, Keycloak│
└─────────────────────────────────────────┘
```

## Module Dependencies

```
mrv-boot          (Spring Boot App)
  ├─ mrv-api      (REST Layer)
  ├─ mrv-security (Auth/RBAC)
  ├─ mrv-infrastructure (Adapters)
  │   ├─ mrv-application (Use Cases)
  │   │   └─ mrv-domain (Core Logic)
  │   └─ mrv-common (Utilities)
  └─ mrv-common   (Utilities)
```

## Environment Variables

Create `.env` file in project root:

```bash
SPRING_PROFILES_ACTIVE=dev
DB_USER=nexa_user
DB_PASSWORD=nexa_password
KAFKA_BOOTSTRAP_SERVERS=localhost:9092
REDIS_HOST=localhost
AWS_REGION=us-east-1
AWS_S3_BUCKET=nexa-carbon-iot-archive
```

## Production Deployment

For production, use `docker-compose.yml` (without dev services):

```bash
docker-compose -f docker/docker-compose.yml up -d
```

Configure environment variables in `.env`:

```bash
POSTGRES_PASSWORD=<strong-password>
KEYCLOAK_ADMIN_PASSWORD=<strong-password>
AWS_ACCESS_KEY_ID=<real-aws-key>
AWS_SECRET_ACCESS_KEY=<real-aws-secret>
```

## Next Steps

1. Review full [README.md](./README.md)
2. Explore code structure and business logic
3. Implement use cases in `mrv-application`
4. Add entity mappings in `mrv-infrastructure`
5. Create integration tests with Testcontainers
6. Deploy to Kubernetes or Cloud Platform

## Support

For issues or questions, check:
- Project README.md for detailed documentation
- Docker logs: `docker logs <service-name>`
- Application logs in `logs/` directory
- Swagger UI for API documentation at http://localhost:8080/swagger-ui.html
