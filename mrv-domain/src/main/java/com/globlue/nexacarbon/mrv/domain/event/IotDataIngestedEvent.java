package com.globlue.nexacarbon.mrv.domain.event;

import com.globlue.nexacarbon.mrv.domain.valueobject.AssetId;
import com.globlue.nexacarbon.mrv.domain.valueobject.IotDataHash;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/**
 * Domain event published when IoT sensor data is ingested from an asset.
 *
 * Triggers downstream processing for emissions calculation.
 */
@Getter
@RequiredArgsConstructor
public class IotDataIngestedEvent implements DomainEvent {
    private final UUID eventId;
    private final Instant occurredAt;
    private final AssetId assetId;
    private final IotDataHash dataHash;
    private final long timestamp;
    private final double energyProduced;
    private final double temperature;
    private final double humidity;

    @Override
    public int getVersion() {
        return 1;
    }

    @Override
    public String getEventType() {
        return "IotDataIngested";
    }
}
