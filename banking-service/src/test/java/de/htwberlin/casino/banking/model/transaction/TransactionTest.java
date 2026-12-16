package de.htwberlin.casino.banking.model.transaction;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    private final Random random = new Random();

    // ---------- Helper ----------

    private Long randomValidUserId() {
        return random.nextLong(1, Long.MAX_VALUE);
    }

    private String randomValidParty() {
        int length = 1 + random.nextInt(Transaction.MAX_PARTY_LENGTH);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append((char) ('a' + random.nextInt(26)));
        }
        return sb.toString();
    }

    // nicht null, nicht 0, positiv oder negativ
    private BigDecimal randomValidAmount() {
        BigDecimal amount = BigDecimal.valueOf(random.nextLong(1, 10_000_000), 2);
        return random.nextBoolean() ? amount : amount.negate();
    }

    private Transaction randomValidTransaction() {
        return new Transaction(randomValidUserId(), randomValidParty(), randomValidAmount());
    }

    // ---------- Konstruktor: gültige Werte ----------

    @RepeatedTest(100)
    void constructor_withValidValues_storesValues() {
        Long userId = randomValidUserId();
        String party = randomValidParty();
        BigDecimal amount = randomValidAmount();

        Transaction transaction = new Transaction(userId, party, amount);

        assertEquals(userId, transaction.getUserId());
        assertEquals(party, transaction.getInvoicingParty());
        assertEquals(amount, transaction.getAmount());
    }

    // ---------- userId ----------

    @Test
    void constructor_withNullUserId_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(null, randomValidParty(), randomValidAmount()));
    }

    @Test
    void constructor_withZeroUserId_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(0L, randomValidParty(), randomValidAmount()));
    }

    @RepeatedTest(20)
    void constructor_withNegativeUserId_throwsException() {
        Long negativeId = random.nextLong(Long.MIN_VALUE, 0);
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(negativeId, randomValidParty(), randomValidAmount()));
    }

    @Test
    void constructor_withExtremeValidUserIds_succeeds() {
        assertDoesNotThrow(() -> new Transaction(1L, randomValidParty(), randomValidAmount()));
        assertDoesNotThrow(() -> new Transaction(Long.MAX_VALUE, randomValidParty(), randomValidAmount()));
    }

    // ---------- invoicingParty ----------

    @Test
    void constructor_withNullParty_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(randomValidUserId(), null, randomValidAmount()));
    }

    @Test
    void constructor_withEmptyParty_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(randomValidUserId(), "", randomValidAmount()));
    }

    @Test
    void constructor_withBlankParty_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(randomValidUserId(), "   ", randomValidAmount()));
    }

    @Test
    void constructor_withPartyOfMaxLength_succeeds() {
        String party = "a".repeat(Transaction.MAX_PARTY_LENGTH);
        assertDoesNotThrow(() -> new Transaction(randomValidUserId(), party, randomValidAmount()));
    }

    @Test
    void constructor_withTooLongParty_throwsException() {
        String party = "a".repeat(Transaction.MAX_PARTY_LENGTH + 1);
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(randomValidUserId(), party, randomValidAmount()));
    }

    // ---------- amount ----------

    @Test
    void constructor_withNullAmount_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(randomValidUserId(), randomValidParty(), null));
    }

    @Test
    void constructor_withZeroAmount_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(randomValidUserId(), randomValidParty(), BigDecimal.ZERO));
    }

    @Test
    void constructor_withZeroAmountDifferentScale_throwsException() {
        // 0.00 ist auch null, obwohl equals(BigDecimal.ZERO) false wäre
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(randomValidUserId(), randomValidParty(), new BigDecimal("0.00")));
    }

    @Test
    void constructor_withSmallestPositiveAndNegativeAmount_succeeds() {
        assertDoesNotThrow(() -> new Transaction(randomValidUserId(), randomValidParty(), new BigDecimal("0.01")));
        assertDoesNotThrow(() -> new Transaction(randomValidUserId(), randomValidParty(), new BigDecimal("-0.01")));
    }

    // ---------- Setter ----------

    @Test
    void setUserId_withInvalidValue_throwsAndKeepsOldValue() {
        Transaction transaction = randomValidTransaction();
        Long oldUserId = transaction.getUserId();

        assertThrows(IllegalArgumentException.class, () -> transaction.setUserId(0L));
        assertEquals(oldUserId, transaction.getUserId());
    }

    @Test
    void setInvoicingParty_withInvalidValue_throwsAndKeepsOldValue() {
        Transaction transaction = randomValidTransaction();
        String oldParty = transaction.getInvoicingParty();

        assertThrows(IllegalArgumentException.class, () -> transaction.setInvoicingParty("   "));
        assertEquals(oldParty, transaction.getInvoicingParty());
    }

    @Test
    void setAmount_withInvalidValue_throwsAndKeepsOldValue() {
        Transaction transaction = randomValidTransaction();
        BigDecimal oldAmount = transaction.getAmount();

        assertThrows(IllegalArgumentException.class, () -> transaction.setAmount(BigDecimal.ZERO));
        assertEquals(oldAmount, transaction.getAmount());
    }

    @RepeatedTest(20)
    void setters_withValidValues_updateValues() {
        Transaction transaction = randomValidTransaction();
        Long newUserId = randomValidUserId();
        String newParty = randomValidParty();
        BigDecimal newAmount = randomValidAmount();

        transaction.setUserId(newUserId);
        transaction.setInvoicingParty(newParty);
        transaction.setAmount(newAmount);

        assertEquals(newUserId, transaction.getUserId());
        assertEquals(newParty, transaction.getInvoicingParty());
        assertEquals(newAmount, transaction.getAmount());
    }
}
