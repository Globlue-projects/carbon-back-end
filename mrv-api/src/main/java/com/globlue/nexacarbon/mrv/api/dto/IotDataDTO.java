package com.globlue.nexacarbon.mrv.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotNull;

/**
 * DTO for IoT sensor data readings.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IotDataDTO {

    @JsonProperty("id")
    private String id;

    @NotNull
    @JsonProperty("asset_id")
    private String assetId;

    @NotNull
    @JsonProperty("timestamp")
    private Long timestamp;

    @JsonProperty("data_hash")
    private String dataHash;

    @NotNull
    @JsonProperty("energy_produced")
    private Double energyProduced;

    @JsonProperty("temperature")
    private Double temperature;

    @JsonProperty("humidity")
    private Double humidity;

    @JsonProperty("irradiance")
    private Double irradiance;

    @JsonProperty("wind_speed")
    private Double windSpeed;

    @JsonProperty("s3_location")
    private String s3Location;

    @JsonProperty("status")
    private String status;

    @JsonProperty("validation_errors")
    private String validationErrors;
}
