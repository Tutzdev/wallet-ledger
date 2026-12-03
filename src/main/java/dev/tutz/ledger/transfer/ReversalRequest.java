package dev.tutz.ledger.transfer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ReversalRequest(@NotBlank @Size(max = 140) String reason) {}
