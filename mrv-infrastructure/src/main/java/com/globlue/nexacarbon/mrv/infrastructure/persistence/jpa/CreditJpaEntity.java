package com.globlue.nexacarbon.mrv.infrastructure.persistence.jpa;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * JPA entity for Carbon Credit aggregate root.
 *
 * Represents verified carbon credits issued after MRV report acceptance.
 */
@Entity
@Table(
    name = "credits",
    indexes = {
        @Index(name = "idx_credit_code", columnList = "credit_code", unique = true),
        @Index(name = "idx_asset_id", columnList = "asset_id"),
        @Index(name = "idx_credit_state", columnList = "state"),
        @Index(name = "idx_issued_date", columnList = "issued_at")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "credit_code", nullable = false, unique = true, length = 50)
    private String creditCode;

    @Column(name = "asset_id", nullable = false)
    private String assetId;

    @Column(name = "report_id", nullable = false)
    private String reportId;

    @Column(nullable = false)
    private Long quantity;

    @Column(nullable = false, length = 50)
    private String state; // EMITIDO, CUSTODIADO, LISTADO, RESERVADO, VENDIDO, APOSENTADO, CANCELADO

    @Column(name = "report_hash", length = 64)
    private String reportHash; // SHA-256 hash

    @Column(name = "issued_at", nullable = false, updatable = false)
    private Instant issuedAt;

    @Column(name = "sold_at")
    private Instant soldAt;

    @Column(name = "buyer_id")
    private String buyerId;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "blockchain_tx_hash", length = 255)
    private String blockchainTxHash;

    @Column(name = "blockchain_address", length = 255)
    private String blockchainAddress;
}
