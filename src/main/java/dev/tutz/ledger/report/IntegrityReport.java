package dev.tutz.ledger.report;

import java.util.List;

public record IntegrityReport(boolean balanced, long unbalancedTransfers, List<CurrencyAmount> netByCurrency) {

    public IntegrityReport {
        netByCurrency = List.copyOf(netByCurrency);
    }
}
