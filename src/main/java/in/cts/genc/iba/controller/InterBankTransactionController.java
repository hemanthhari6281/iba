package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.transaction.inter.InterBankTransactionRequest;
import in.cts.genc.iba.entity.InterBankTransaction;
import in.cts.genc.iba.service.InterBankTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transactions/inter-bank")
@RequiredArgsConstructor
public class InterBankTransactionController {

    private final InterBankTransactionService service;

    @PostMapping
    public ResponseEntity<InterBankTransaction> initiateTransaction(@RequestBody InterBankTransactionRequest request) {
        InterBankTransaction transaction = service.initiateTransaction(request);
        return ResponseEntity.ok(transaction);
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<InterBankTransaction> completeTransaction(@PathVariable String id) {
        InterBankTransaction transaction = service.completeTransaction(id);
        return ResponseEntity.ok(transaction);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InterBankTransaction> getTransactionById(@PathVariable String id) {
        InterBankTransaction transaction = service.getById(id);
        return ResponseEntity.ok(transaction);
    }

    @GetMapping
    public ResponseEntity<List<InterBankTransaction>> getAllTransactions() {
        List<InterBankTransaction> transactions = service.getAll();
        return ResponseEntity.ok(transactions);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransactionById(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.ok("Transaction with ID " + id + " deleted successfully.");
    }
}
