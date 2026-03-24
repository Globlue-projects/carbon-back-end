package com.globlue.nexacarbon.mrv.api.controller;

import com.globlue.nexacarbon.mrv.api.dto.MrvReportDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for MRV Report management.
 *
 * Endpoints for submitting, verifying, and managing MRV reports.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/mrv-reports")
@Tag(name = "MRV Reports", description = "Monitoring, Reporting & Verification report endpoints")
public class MrvReportController {

    @PostMapping
    @Operation(summary = "Create and submit MRV report")
    public ResponseEntity<MrvReportDTO> submitReport(@RequestBody MrvReportDTO request) {
        log.info("Submitting MRV report: {}", request.getReportCode());
        // TODO: Implement report submission
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get MRV report by ID")
    public ResponseEntity<MrvReportDTO> getReport(@PathVariable String id) {
        log.info("Getting MRV report: {}", id);
        // TODO: Implement report retrieval
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/verify")
    @Operation(summary = "Verify and accept MRV report")
    public ResponseEntity<MrvReportDTO> verifyReport(
        @PathVariable String id,
        @RequestBody MrvReportDTO request) {
        log.info("Verifying MRV report: {}", id);
        // TODO: Implement report verification
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/reject")
    @Operation(summary = "Reject MRV report")
    public ResponseEntity<MrvReportDTO> rejectReport(
        @PathVariable String id,
        @RequestParam String rejectionReason) {
        log.info("Rejecting MRV report: {} - reason: {}", id, rejectionReason);
        // TODO: Implement report rejection
        return ResponseEntity.ok().build();
    }

    @GetMapping("/asset/{assetId}")
    @Operation(summary = "Get reports for an asset")
    public ResponseEntity<?> getAssetReports(@PathVariable String assetId) {
        log.info("Getting reports for asset: {}", assetId);
        // TODO: Implement report listing
        return ResponseEntity.ok().build();
    }
}
