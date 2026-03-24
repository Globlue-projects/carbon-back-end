package com.globlue.nexacarbon.mrv.api.controller;

import com.globlue.nexacarbon.mrv.api.dto.IotDataDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for IoT data ingestion and retrieval.
 *
 * Endpoints for plants to submit sensor readings and for retrieval of historical data.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/iot-data")
@Tag(name = "IoT Data", description = "Sensor data ingestion and retrieval endpoints")
public class IotDataController {

    @PostMapping
    @Operation(summary = "Ingest IoT sensor data")
    public ResponseEntity<IotDataDTO> ingestData(@RequestBody IotDataDTO request) {
        log.info("Ingesting IoT data for asset: {}", request.getAssetId());
        // TODO: Implement IoT data ingestion
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/batch")
    @Operation(summary = "Ingest batch of IoT sensor data")
    public ResponseEntity<?> ingestBatch(@RequestBody IotDataDTO[] requests) {
        log.info("Ingesting batch of {} IoT data points", requests.length);
        // TODO: Implement batch IoT data ingestion
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get IoT data by ID")
    public ResponseEntity<IotDataDTO> getData(@PathVariable String id) {
        log.info("Getting IoT data: {}", id);
        // TODO: Implement IoT data retrieval
        return ResponseEntity.ok().build();
    }

    @GetMapping("/asset/{assetId}")
    @Operation(summary = "Get IoT data for asset")
    public ResponseEntity<?> getAssetData(
        @PathVariable String assetId,
        @RequestParam(required = false) Long startTime,
        @RequestParam(required = false) Long endTime) {
        log.info("Getting IoT data for asset: {} from {} to {}", assetId, startTime, endTime);
        // TODO: Implement asset IoT data retrieval with time range
        return ResponseEntity.ok().build();
    }
}
