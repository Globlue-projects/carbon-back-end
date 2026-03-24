package com.globlue.nexacarbon.mrv.infrastructure.persistence.jpa;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * JPA entity for MRV Report aggregate root.
 *
 * Represents Monitoring, Reporting & Verification reports submitted by generators
 * and verified by VVBs (Verification and Validation Bodies).
 */
@Entity
@Table(
    name = "mrv_reports",
    indexes = {
        @Index(name = "idx_report_code", columnList = "report_code", unique = true),
        @Index(name = "idx_asset_id", columnList = "asset_id"),
        @Index(name = "idx_status", columnList = "status"),
        @Index(name = "idx_period_start", columnList = "period_start"),
        @Index(name = "idx_submitted_at", columnList = "submitted_at")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MrvReportJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "report_code", nullable = false, unique = true, length = 50)
    private String reportCode;

    @Column(name = "asset_id", nullable = false)
    private String assetId;

    @Column(nullable = false, length = 50)
    private String methodology; // ACM0002, AMS_III_D

    @Column(name = "period_start", nullable = false)
    private Long periodStart; // Unix timestamp

    @Column(name = "period_end", nullable = false)
    private Long periodEnd;

    @Column(name = "total_emissions_avoided", nullable = false)
    private Double totalEmissionsAvoided; // kg CO2e

    @Column(name = "total_energy_produced")
    private Double totalEnergyProduced; // kWh

    @Column(name = "report_hash", nullable = false, length = 64)
    private String reportHash; // SHA-256

    @Column(nullable = false, length = 50)
    private String status; // DRAFT, SUBMITTED, VERIFYING, VERIFIED, ACCEPTED, REJECTED, FINALIZED

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "submitted_at")
    private Instant submittedAt;

    @Column(name = "verified_at")
    private Instant verifiedAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "generator_id", length = 255)
    private String generatorId;

    @Column(name = "verifier_id", length = 255)
    private String verifierId;

    @Column(name = "rejection_reason", length = 500)
    private String rejectionReason;

    @Column(name = "blockchain_tx_hash", length = 255)
    private String blockchainTxHash;
}
