package de.htwberlin.casino.banking.controller.transaction;

import de.htwberlin.casino.banking.controller.transaction.request.RTransactionRequest;
import de.htwberlin.casino.banking.controller.transaction.request.RTransactionUpdateRequest;
import de.htwberlin.casino.banking.controller.transaction.view.RTransactionView;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/casino/bank/api")
public interface ITransactionController {

    @GetMapping("/transactions")
    ResponseEntity<List<RTransactionView>> listTransactions();

    @GetMapping("/transactions/party/{invoicingParty}")
    ResponseEntity<List<RTransactionView>> listTransactionsByParty(
            @PathVariable String invoicingParty);

    @GetMapping("/transactions/user/{id}")
    ResponseEntity<List<RTransactionView>> listTransactionsByUser(
            @Positive @PathVariable Long id);

    @PostMapping("/transaction/user/{id}")
    ResponseEntity<RTransactionView> createTransaction(
            @Positive @PathVariable Long id,
            @Valid @RequestBody RTransactionRequest request);

    @GetMapping("/transaction/{id}")
    ResponseEntity<RTransactionView> getTransaction(
            @Positive @PathVariable Long id);

    @PutMapping("/transaction/{id}")
    ResponseEntity<RTransactionView> updateTransaction(
            @Positive @PathVariable Long id,
            @Valid @RequestBody RTransactionUpdateRequest request);

    @DeleteMapping("/transaction/{id}")
    ResponseEntity<RTransactionView> deleteTransaction(
            @Positive @PathVariable Long id);
}
