package dev.tutz.ledger.outbox;

import java.time.Instant;
import java.util.UUID;

public record OutboxMessage(
    UUID id,
    UUID aggregateId,
    String eventType,
    String payload,
    Instant occurredAt) {

    static OutboxMessage from(OutboxEvent event) {
        return new OutboxMessage(
            event.getId(),
            event.getAggregateId(),
            event.getEventType(),
            event.getPayload(),
            event.getCreatedAt());
    }
}
