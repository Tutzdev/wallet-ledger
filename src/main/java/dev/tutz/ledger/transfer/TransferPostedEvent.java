package dev.tutz.ledger.transfer;

import dev.tutz.ledger.money.CurrencyCode;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransferPostedEvent(
    UUID transferId,
    TransferType type,
    UUID sourceAccountId,
    UUID destinationAccountId,
    BigDecimal amount,
    CurrencyCode currency,
    String description,
    UUID reversalOfId,
    String idempotencyKey,
    Instant postedAt) {

    static TransferPostedEvent from(Transfer transfer) {
        return new TransferPostedEvent(
            transfer.getId(),
            transfer.getType(),
            transfer.getSourceAccountId(),
            transfer.getDestinationAccountId(),
            transfer.getCurrency().toDecimal(transfer.getAmountMinor()),
            transfer.getCurrency(),
            transfer.getDescription(),
            transfer.getReversalOfId(),
            transfer.getIdempotencyKey(),
            transfer.getCreatedAt());
    }
}
