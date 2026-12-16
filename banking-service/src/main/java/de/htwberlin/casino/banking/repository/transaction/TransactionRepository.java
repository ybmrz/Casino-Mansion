package de.htwberlin.casino.banking.repository.transaction;

import de.htwberlin.casino.banking.model.transaction.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUserId(Long userId);
    List<Transaction> findByInvoicingParty(String invoicingParty);
}
