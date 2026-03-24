package com.globlue.nexacarbon.mrv.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * DTO for Carbon Credit.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditDTO {

    @JsonProperty("id")
    private String id;

    @JsonProperty("credit_code")
    private String creditCode;

    @JsonProperty("asset_id")
    private String assetId;

    @JsonProperty("report_id")
    private String reportId;

    @JsonProperty("quantity")
    private Long quantity;

    @JsonProperty("state")
    private String state;

    @JsonProperty("report_hash")
    private String reportHash;

    @JsonProperty("issued_at")
    private Instant issuedAt;

    @JsonProperty("sold_at")
    private Instant soldAt;

    @JsonProperty("buyer_id")
    private String buyerId;

    @JsonProperty("blockchain_tx_hash")
    private String blockchainTxHash;

    @JsonProperty("blockchain_address")
    private String blockchainAddress;
}
