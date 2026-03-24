package com.globlue.nexacarbon.mrv.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for Asset (renewable/thermal energy plant).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssetDTO {

    @JsonProperty("id")
    private String id;

    @NotBlank
    @JsonProperty("asset_code")
    private String assetCode;

    @NotBlank
    @JsonProperty("name")
    private String name;

    @NotNull
    @JsonProperty("asset_type")
    private String assetType;

    @NotNull
    @JsonProperty("methodology")
    private String methodology;

    @NotBlank
    @JsonProperty("location")
    private String location;

    @JsonProperty("capacity_kwh")
    private Double capacityKwh;

    @JsonProperty("status")
    private String status;

    @JsonProperty("organization_id")
    private String organizationId;
}
