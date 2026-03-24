package com.globlue.nexacarbon.mrv.api.controller;

import com.globlue.nexacarbon.mrv.api.dto.AssetDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for Asset management.
 *
 * Endpoints for registering and managing renewable/thermal energy plants.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/assets")
@Tag(name = "Assets", description = "Asset (plant) management endpoints")
public class AssetController {

    @PostMapping
    @Operation(summary = "Register a new asset")
    public ResponseEntity<AssetDTO> createAsset(@RequestBody AssetDTO request) {
        log.info("Creating asset: {}", request.getAssetCode());
        // TODO: Implement asset creation
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get asset by ID")
    public ResponseEntity<AssetDTO> getAsset(@PathVariable String id) {
        log.info("Getting asset: {}", id);
        // TODO: Implement asset retrieval
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update asset")
    public ResponseEntity<AssetDTO> updateAsset(
        @PathVariable String id,
        @RequestBody AssetDTO request) {
        log.info("Updating asset: {}", id);
        // TODO: Implement asset update
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete asset")
    public ResponseEntity<Void> deleteAsset(@PathVariable String id) {
        log.info("Deleting asset: {}", id);
        // TODO: Implement asset deletion
        return ResponseEntity.noContent().build();
    }
}
