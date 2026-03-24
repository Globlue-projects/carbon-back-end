# Nexa Carbon MRV Engine

Monitoring, Reporting & Verification (MRV) engine for the Nexa Carbon voluntary carbon market platform.

## Overview

The MRV Engine collects IoT data from renewable and thermal energy plants, calculates emissions avoided using approved methodologies (ACM0002 for Solar/Wind, AMS-III.D for Diesel), generates auditable reports, and manages the complete lifecycle of carbon credits.

## Architecture

### Hexagonal Architecture (Ports & Adapters)

```
┌─────────────────────────────────────────────────────────────┐
│                     REST API Layer (mrv-api)                │
│          Controllers, DTOs, Exception Handlers, Swagger      │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│                   Application Layer (mrv-application)        │
│    Use Cases (Input Ports), Repository Interfaces (Output)   │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│                   Domain Layer (mrv-domain)                  │
│     Entities, Value Objects, Domain Events, Exceptions       │
│         (Pure business logic, zero dependencies)             │
└─────────────────────────────────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│               Infrastructure Layer (mrv-infrastructure)      │
│   JPA Repos, Kafka Producers/Consumers, S3, Web3j Adapters   │
│                    Redis, Keycloak Config                    │
└─────────────────────────────────────────────────────────────┘

Additional Modules:
- mrv-security: OAuth2/OIDC with Keycloak, RBAC, JWT validation
- mrv-common: Utilities, constants, hashing
- mrv-boot: Spring Boot main application
```

## Modules

### mrv-domain
Pure domain layer with zero external dependencies.
- Entities and aggregates
- Value objects (AssetId, CreditId, MrvReportHash, IotDataHash)
- Domain events (IotDataIngestedEvent, EmissionsCalculatedEvent, etc.)
- Business exceptions
- Enums (CreditState, Methodology, AssetType, ReportStatus)

### mrv-application
Application service layer with use case implementations.
- Input ports (use cases)
- Output ports (repository, event, and service contracts)
- Business logic orchestration

### mrv-infrastructure
Adapter implementations for external systems.
- JPA entity mappings and repositories
- Kafka producers/consumers for events
- S3 client for WORM IoT data archival
- Web3j adapter for blockchain integration
- Redis caching configuration

### mrv-api
REST API layer.
- Controllers (Asset, Credit, MRV Report, IoT Data)
- DTOs with JSON serialization
- OpenAPI 3.0 documentation
- Global exception handler

### mrv-security
Security configuration.
- Keycloak OAuth2/OIDC integration
- JWT validation and role extraction
- RBAC annotations (@RequireGerador, @RequireVvb, @RequireAdmin)
- CORS configuration

### mrv-common
Shared utilities and constants.
- HashUtil: SHA-256 hashing for data integrity
- DateUtil: Date/time conversions
- MrvConstants: Application-wide constants

### mrv-boot
Spring Boot application entrypoint.
- Main class (MrvApplication)
- application.yml configuration
- Flyway database migrations
- Docker and deployment configuration

## Technology Stack

- **Java**: 21 LTS
- **Spring Boot**: 3.3.x
- **Spring Framework**: 6.0.x
- **Spring Security**: OAuth2/OIDC with Keycloak
- **Spring Data JPA**: Entity persistence
- **Spring Data Redis**: Caching
- **Spring Kafka**: Event messaging
- **PostgreSQL**: 15 with TimescaleDB
- **Flyway**: Database migrations
- **MapStruct**: DTO mapping
- **Web3j**: Blockchain integration
- **Apache Commons Math**: Scientific calculations
- **AWS SDK**: S3 integration
- **Testcontainers**: Integration testing

## Kafka Topics

| Topic | Purpose |
|-------|---------|
| `mrv.data.raw` | Raw IoT sensor data ingestion |
| `mrv.emissions.calculated` | Calculated emissions results |
| `mrv.report.submitted` | MRV reports submitted for verification |
| `mrv.report.verified` | Verified reports with issued credits |
| `mrv.alert.data_failure` | Data integrity failures and alerts |

## Database Schema

### Key Tables

- **assets**: Renewable/thermal energy plants
- **iot_data**: Sensor readings (15-minute intervals)
- **mrv_reports**: Monitoring, reporting & verification reports
- **credits**: Carbon credits with lifecycle states
- **domain_events**: Event sourcing audit log
- **audit_log**: Compliance audit trail

## Credit Lifecycle States

```
EMITIDO → CUSTODIADO → LISTADO → RESERVADO → VENDIDO → APOSENTADO
    └─────────────────────────→ CANCELADO ←─────────────────────┘
```

## RBAC Roles

- **ROLE_GERADOR**: Plant operator/generator - can submit IoT data and MRV reports
- **ROLE_VVB**: Verification & Validation Body - can verify and approve reports
- **ROLE_COMPRADOR**: Carbon credit buyer - can view and purchase credits
- **ROLE_ADMIN**: Platform administrator - full system access

## Getting Started

### Prerequisites

- Java 21 LTS
- Maven 3.9+
- Docker & Docker Compose

### Local Development

1. **Start services**:
```bash
cd docker
docker-compose -f docker-compose.yml -f docker-compose.dev.yml up -d
```

2. **Build project**:
```bash
mvn clean package
```

3. **Run application**:
```bash
mvn -f mrv-boot/pom.xml spring-boot:run
```

Application available at: http://localhost:8080

### Service URLs

- **Application**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Keycloak Admin**: http://localhost:8080/admin (admin/admin)
- **PostgreSQL**: localhost:5432 (nexa_user/nexa_password)
- **Kafka UI**: http://localhost:8081
- **PgAdmin**: http://localhost:5050 (admin@example.com/admin)
- **Redis Commander**: http://localhost:8082
- **LocalStack (S3)**: http://localhost:4566

### Default Users

All users have password: `password123`

- **gerador-user**: Plant operator
- **vvb-user**: Verification body
- **comprador-user**: Credit buyer
- **admin-user**: Administrator

## API Endpoints

### Assets
- `POST /api/v1/assets` - Register asset
- `GET /api/v1/assets/{id}` - Get asset details
- `PUT /api/v1/assets/{id}` - Update asset
- `DELETE /api/v1/assets/{id}` - Delete asset

### IoT Data
- `POST /api/v1/iot-data` - Ingest sensor data
- `POST /api/v1/iot-data/batch` - Batch ingest
- `GET /api/v1/iot-data/{id}` - Get data point
- `GET /api/v1/iot-data/asset/{assetId}` - Get asset data

### MRV Reports
- `POST /api/v1/mrv-reports` - Submit report
- `GET /api/v1/mrv-reports/{id}` - Get report
- `PUT /api/v1/mrv-reports/{id}/verify` - Verify report
- `PUT /api/v1/mrv-reports/{id}/reject` - Reject report
- `GET /api/v1/mrv-reports/asset/{assetId}` - Get asset reports

### Credits
- `GET /api/v1/credits/{id}` - Get credit
- `PUT /api/v1/credits/{id}/state` - Transition state
- `PUT /api/v1/credits/{id}/reserve` - Reserve credit
- `PUT /api/v1/credits/{id}/sell` - Sell credit
- `PUT /api/v1/credits/{id}/retire` - Retire credit

## Environment Variables

```bash
# Database
DB_USER=nexa_user
DB_PASSWORD=nexa_password

# Kafka
KAFKA_BOOTSTRAP_SERVERS=localhost:9092

# Redis
REDIS_HOST=localhost
REDIS_PORT=6379

# AWS/S3
AWS_REGION=us-east-1
AWS_S3_BUCKET=nexa-carbon-iot-archive
AWS_ACCESS_KEY_ID=minioadmin
AWS_SECRET_ACCESS_KEY=minioadmin
AWS_ENDPOINT_URL=http://localhost:4566

# Keycloak
KEYCLOAK_ISSUER_URI=http://localhost:8080/realms/nexa-carbon
KEYCLOAK_JWK_SET_URI=http://localhost:8080/realms/nexa-carbon/protocol/openid-connect/certs

# Server
SERVER_PORT=8080
```

## Running Tests

```bash
# All tests
mvn test

# Specific module
mvn -f mrv-domain/pom.xml test

# Integration tests with Testcontainers
mvn -f mrv-infrastructure/pom.xml verify
```

## Building Docker Image

```bash
docker build -t nexa-carbon-mrv:latest .
```

## Production Deployment

See `docker-compose.yml` for production configuration.

## License

Apache License 2.0

## Contact

Nexa Carbon - https://www.globlue.com
