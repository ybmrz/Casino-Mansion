package de.htwberlin.casino.banking.model.transaction;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "transactions")
public class Transaction {

    public static final int MAX_PARTY_LENGTH = 50;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nur die ID, kein User-Objekt: die Sub-Domänen User und Transaction
    // bleiben in der Vertical Slice Architecture voneinander getrennt.
    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false, length = MAX_PARTY_LENGTH)
    private String invoicingParty;

    @Column(nullable = false)
    private BigDecimal amount;

    protected Transaction() {
        // für JPA
    }

    public Transaction(Long userId, String invoicingParty, BigDecimal amount) {
        this.userId = validateUserId(userId);
        this.invoicingParty = validateInvoicingParty(invoicingParty);
        this.amount = validateAmount(amount);
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getInvoicingParty() {
        return invoicingParty;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setUserId(Long userId) {
        this.userId = validateUserId(userId);
    }

    public void setInvoicingParty(String invoicingParty) {
        this.invoicingParty = validateInvoicingParty(invoicingParty);
    }

    public void setAmount(BigDecimal amount) {
        this.amount = validateAmount(amount);
    }

    private static Long validateUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("UserId must not be null");
        }
        if (userId <= 0) {
            throw new IllegalArgumentException("UserId must be positive");
        }
        return userId;
    }

    private static String validateInvoicingParty(String invoicingParty) {
        if (invoicingParty == null) {
            throw new IllegalArgumentException("Invoicing party must not be null");
        }
        if (invoicingParty.isBlank()) {
            throw new IllegalArgumentException("Invoicing party must not be blank");
        }
        if (invoicingParty.length() > MAX_PARTY_LENGTH) {
            throw new IllegalArgumentException("Invoicing party must not be longer than " + MAX_PARTY_LENGTH);
        }
        return invoicingParty;
    }

    private static BigDecimal validateAmount(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount must not be null");
        }
        // signum() statt equals(BigDecimal.ZERO), damit auch 0.00 erkannt wird
        if (amount.signum() == 0) {
            throw new IllegalArgumentException("Amount must not be zero");
        }
        return amount;
    }
}
