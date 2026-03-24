package com.globlue.nexacarbon.mrv.infrastructure.adapter;

import com.globlue.nexacarbon.mrv.application.port.out.EventPublisher;
import com.globlue.nexacarbon.mrv.domain.event.DomainEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Kafka-based implementation of EventPublisher.
 *
 * Publishes domain events to Kafka topics for asynchronous processing.
 */
@Slf4j
@Component
public class KafkaEventPublisher implements EventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaEventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publish(DomainEvent event) {
        String topic = mapEventTypeToTopic(event.getEventType());
        kafkaTemplate.send(topic, event.getEventId().toString(), event);
        log.debug("Published domain event: type={}, id={}, topic={}",
            event.getEventType(), event.getEventId(), topic);
    }

    @Override
    public void publishAll(Iterable<DomainEvent> events) {
        events.forEach(this::publish);
    }

    private String mapEventTypeToTopic(String eventType) {
        return switch (eventType) {
            case "IotDataIngested" -> "mrv.data.raw";
            case "EmissionsCalculated" -> "mrv.emissions.calculated";
            case "MrvReportSubmitted" -> "mrv.report.submitted";
            case "MrvReportVerified" -> "mrv.report.verified";
            case "DataIntegrityFailure" -> "mrv.alert.data_failure";
            default -> "mrv.events.generic";
        };
    }
}
