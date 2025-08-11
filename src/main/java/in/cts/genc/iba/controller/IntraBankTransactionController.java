package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.transaction.intra.IntraBankTransactionRequest;
import in.cts.genc.iba.entity.IntraBankTransaction;
import in.cts.genc.iba.service.IntraBankTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transactions/intra-bank")
@RequiredArgsConstructor
public class IntraBankTransactionController {

    private final IntraBankTransactionService transactionService;

    @PostMapping("/")
    public ResponseEntity<IntraBankTransaction> makeTransfer(@RequestBody IntraBankTransactionRequest request) {
        IntraBankTransaction transaction = transactionService.transfer(request);
        return ResponseEntity.ok(transaction);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<IntraBankTransaction>> getTransactionsByCustomer(@PathVariable String customerId) {
        List<IntraBankTransaction> transactions = transactionService.getAllTransactionsByUserId(customerId);
        return ResponseEntity.ok(transactions);
    }
}
