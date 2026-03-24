package com.globlue.nexacarbon.mrv.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;

/**
 * DTO for MRV Report.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MrvReportDTO {

    @JsonProperty("id")
    private String id;

    @NotBlank
    @JsonProperty("report_code")
    private String reportCode;

    @NotNull
    @JsonProperty("asset_id")
    private String assetId;

    @NotNull
    @JsonProperty("methodology")
    private String methodology;

    @NotNull
    @JsonProperty("period_start")
    private Long periodStart;

    @NotNull
    @JsonProperty("period_end")
    private Long periodEnd;

    @NotNull
    @JsonProperty("total_emissions_avoided")
    private Double totalEmissionsAvoided;

    @JsonProperty("total_energy_produced")
    private Double totalEnergyProduced;

    @JsonProperty("report_hash")
    private String reportHash;

    @JsonProperty("status")
    private String status;

    @JsonProperty("created_at")
    private Instant createdAt;

    @JsonProperty("submitted_at")
    private Instant submittedAt;

    @JsonProperty("verified_at")
    private Instant verifiedAt;

    @JsonProperty("generator_id")
    private String generatorId;

    @JsonProperty("verifier_id")
    private String verifierId;

    @JsonProperty("rejection_reason")
    private String rejectionReason;

    @JsonProperty("blockchain_tx_hash")
    private String blockchainTxHash;
}
