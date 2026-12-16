package de.htwberlin.casino.banking.controller.user.view;

import java.math.BigDecimal;

public record RBalanceView(
        Long userId,
        String firstName,
        String lastName,
        BigDecimal currentBalance
) {}
