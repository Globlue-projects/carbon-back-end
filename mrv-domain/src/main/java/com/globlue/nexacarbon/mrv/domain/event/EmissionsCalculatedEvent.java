package com.globlue.nexacarbon.mrv.domain.event;

import com.globlue.nexacarbon.mrv.domain.valueobject.AssetId;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * Domain event published when emissions avoided are calculated from IoT data.
 *
 * Fires after applying methodology (ACM0002 or AMS-III.D).
 * Used for aggregation into MRV reports.
 */
@Getter
@RequiredArgsConstructor
public class EmissionsCalculatedEvent implements DomainEvent {
    private final UUID eventId;
    private final Instant occurredAt;
    private final AssetId assetId;
    private final double emissionsAvoided; // kg CO2e
    private final double energyProduced; // kWh
    private final String methodology;
    private final long periodStart;
    private final long periodEnd;

    @Override
    public int getVersion() {
        return 1;
    }

    @Override
    public String getEventType() {
        return "EmissionsCalculated";
    }
}
