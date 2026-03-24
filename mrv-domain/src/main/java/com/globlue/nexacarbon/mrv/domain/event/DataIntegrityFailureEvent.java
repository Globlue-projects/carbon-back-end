package com.globlue.nexacarbon.mrv.domain.event;

import com.globlue.nexacarbon.mrv.domain.valueobject.AssetId;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * Domain event published when IoT data fails integrity validation.
 *
 * Indicates corruption, tamper attempt, or transmission failure.
 * Triggers alert notification and potential re-transmission request.
 */
@Getter
@RequiredArgsConstructor
public class DataIntegrityFailureEvent implements DomainEvent {
    private final UUID eventId;
    private final Instant occurredAt;
    private final AssetId assetId;
    private final String failureReason;
    private final String expectedHash;
    private final String receivedHash;
    private final long failureTimestamp;

    @Override
    public int getVersion() {
        return 1;
    }

    @Override
    public String getEventType() {
        return "DataIntegrityFailure";
    }
}
