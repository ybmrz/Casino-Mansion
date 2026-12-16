package de.htwberlin.casino.banking.controller.transaction.view;

import java.math.BigDecimal;

public record RTransactionView(
        Long transactionId,
        Long userId,
        String invoicingParty,
        BigDecimal amount
) {}
