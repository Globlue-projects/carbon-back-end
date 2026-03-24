package com.globlue.nexacarbon.mrv.api.controller;

import com.globlue.nexacarbon.mrv.api.dto.CreditDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for Carbon Credit management.
 *
 * Endpoints for viewing, transferring, and managing carbon credit lifecycle.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/credits")
@Tag(name = "Credits", description = "Carbon credit management endpoints")
public class CreditController {

    @GetMapping("/{id}")
    @Operation(summary = "Get credit by ID")
    public ResponseEntity<CreditDTO> getCredit(@PathVariable String id) {
        log.info("Getting credit: {}", id);
        // TODO: Implement credit retrieval
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/state")
    @Operation(summary = "Transition credit state")
    public ResponseEntity<CreditDTO> transitionCreditState(
        @PathVariable String id,
        @RequestBody CreditDTO request) {
        log.info("Transitioning credit state: {}", id);
        // TODO: Implement credit state transition
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/reserve")
    @Operation(summary = "Reserve credit for purchase")
    public ResponseEntity<CreditDTO> reserveCredit(@PathVariable String id) {
        log.info("Reserving credit: {}", id);
        // TODO: Implement credit reservation
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/sell")
    @Operation(summary = "Mark credit as sold")
    public ResponseEntity<CreditDTO> sellCredit(
        @PathVariable String id,
        @RequestParam String buyerId) {
        log.info("Selling credit: {} to buyer: {}", id, buyerId);
        // TODO: Implement credit sale
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/retire")
    @Operation(summary = "Retire credit from circulation")
    public ResponseEntity<CreditDTO> retireCredit(@PathVariable String id) {
        log.info("Retiring credit: {}", id);
        // TODO: Implement credit retirement
        return ResponseEntity.ok().build();
    }
}
