package com.globlue.nexacarbon.mrv.domain.event;

import com.globlue.nexacarbon.mrv.domain.valueobject.CreditId;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * Domain event published when an MRV report passes verification.
 *
 * Triggers credit generation and issuance.
 */
@Getter
@RequiredArgsConstructor
public class MrvReportVerifiedEvent implements DomainEvent {
    private final UUID eventId;
    private final Instant occurredAt;
    private final UUID reportId;
    private final long creditsIssued;
    private final String verifierName;

    @Override
    public int getVersion() {
        return 1;
    }

    @Override
    public String getEventType() {
        return "MrvReportVerified";
    }
}
