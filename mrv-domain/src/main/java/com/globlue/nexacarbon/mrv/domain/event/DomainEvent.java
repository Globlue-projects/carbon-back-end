package com.globlue.nexacarbon.mrv.domain.event;

import java.time.Instant;
import java.util.UUID;

/**
 * Base interface for domain events.
 *
 * Domain events represent significant state changes in the core business logic.
 * They are published to enable eventual consistency and cross-module communication.
 *
 * All domain events must have:
 * - Unique event ID
 * - Timestamp of occurrence
 * - Optional aggregate root ID (asset, credit, report)
 */
public interface DomainEvent {
    /**
     * Unique event identifier.
     */
    UUID getEventId();

    /**
     * When the event occurred.
     */
    Instant getOccurredAt();

    /**
     * Event version for schema evolution.
     */
    int getVersion();

    /**
     * Event type name for routing.
     */
    String getEventType();
}
