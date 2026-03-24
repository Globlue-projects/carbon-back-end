package com.globlue.nexacarbon.mrv.infrastructure.persistence.jpa;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * JPA entity for Asset aggregate root.
 *
 * Represents renewable or thermal energy generation plants.
 */
@Entity
@Table(
    name = "assets",
    indexes = {
        @Index(name = "idx_asset_code", columnList = "asset_code", unique = true),
        @Index(name = "idx_asset_type", columnList = "asset_type"),
        @Index(name = "idx_methodology", columnList = "methodology")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssetJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "asset_code", nullable = false, unique = true, length = 50)
    private String assetCode;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "asset_type", nullable = false, length = 50)
    private String assetType; // SOLAR, WIND, DIESEL, HYBRID

    @Column(nullable = false, length = 50)
    private String methodology; // ACM0002, AMS_III_D

    @Column(nullable = false, length = 255)
    private String location;

    @Column(name = "capacity_kwh")
    private Double capacityKwh;

    @Column(nullable = false, length = 50)
    private String status; // ACTIVE, INACTIVE, DECOMMISSIONED

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "organization_id", length = 255)
    private String organizationId;
}
