package com.globlue.nexacarbon.mrv.application.port.out;

import com.globlue.nexacarbon.mrv.domain.event.DomainEvent;

/**
 * Output port for publishing domain events.
 *
 * Adapter implementations will provide Kafka, RabbitMQ, in-memory, etc.
 */
public interface EventPublisher {

    /**
     * Publish a domain event to subscribers.
     *
     * @param event the event to publish
     */
    void publish(DomainEvent event);

    /**
     * Publish multiple domain events.
     *
     * @param events the events to publish
     */
    void publishAll(Iterable<DomainEvent> events);
}
