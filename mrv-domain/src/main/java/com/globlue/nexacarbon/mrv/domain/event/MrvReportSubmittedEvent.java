package com.globlue.nexacarbon.mrv.domain.event;

import com.globlue.nexacarbon.mrv.domain.valueobject.AssetId;
import com.globlue.nexacarbon.mrv.domain.valueobject.MrvReportHash;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * Domain event published when an MRV report is submitted for verification.
 *
 * Notifies verifiers (VVB) to begin verification process.
 * Report hash enables blockchain auditing and tampering detection.
 */
@Getter
@RequiredArgsConstructor
public class MrvReportSubmittedEvent implements DomainEvent {
    private final UUID eventId;
    private final Instant occurredAt;
    private final UUID reportId;
    private final AssetId assetId;
    private final MrvReportHash reportHash;
    private final long startDate;
    private final long endDate;
    private final double totalEmissionsAvoided;
    private final String methodology;

    @Override
    public int getVersion() {
        return 1;
    }

    @Override
    public String getEventType() {
        return "MrvReportSubmitted";
    }
}
