FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /build

# Copy pom files
COPY pom.xml .
COPY mrv-domain/pom.xml mrv-domain/
COPY mrv-application/pom.xml mrv-application/
COPY mrv-infrastructure/pom.xml mrv-infrastructure/
COPY mrv-api/pom.xml mrv-api/
COPY mrv-security/pom.xml mrv-security/
COPY mrv-common/pom.xml mrv-common/
COPY mrv-boot/pom.xml mrv-boot/

# Copy source code
COPY . .

# Build application
RUN mvn clean package -DskipTests=true

# Runtime stage
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copy built jar
COPY --from=builder /build/mrv-boot/target/*.jar app.jar

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8080/actuator/health || exit 1

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
