package com.globlue.nexacarbon.mrv.infrastructure.persistence.jpa;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * JPA entity for IoT sensor data readings.
 *
 * Stores metadata and hash references for sensor data collected every 15 minutes.
 * Actual data archived to S3 WORM storage.
 */
@Entity
@Table(
    name = "iot_data",
    indexes = {
        @Index(name = "idx_asset_id", columnList = "asset_id"),
        @Index(name = "idx_timestamp", columnList = "timestamp"),
        @Index(name = "idx_asset_timestamp", columnList = "asset_id, timestamp")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IotDataJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "asset_id", nullable = false)
    private String assetId;

    @Column(nullable = false)
    private Long timestamp; // Unix timestamp

    @Column(name = "data_hash", nullable = false, length = 64)
    private String dataHash; // SHA-256

    @Column(name = "energy_produced", nullable = false)
    private Double energyProduced; // kWh

    @Column
    private Double temperature; // Celsius

    @Column
    private Double humidity; // Percentage

    @Column
    private Double irradiance; // W/m2 (solar)

    @Column(name = "wind_speed")
    private Double windSpeed; // m/s (wind)

    @Column(name = "s3_location", length = 255)
    private String s3Location; // S3 URI to archived data

    @Column(name = "ingestion_at", nullable = false, updatable = false)
    private Instant ingestionAt;

    @Column
    private String status; // VALID, INVALID, CORRECTED

    @Column(name = "validation_errors", length = 500)
    private String validationErrors;
}
