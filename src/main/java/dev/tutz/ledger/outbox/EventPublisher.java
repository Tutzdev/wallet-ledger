package dev.tutz.ledger.outbox;

public interface EventPublisher {

    void publish(OutboxMessage message);
}
