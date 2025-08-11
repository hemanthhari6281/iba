package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.account.AccountDto;
import in.cts.genc.iba.dto.transaction.inter.InterBankTransactionRequest;
import in.cts.genc.iba.entity.Beneficiary;
import in.cts.genc.iba.entity.InterBankTransaction;
import in.cts.genc.iba.enums.TransactionStatus;
import in.cts.genc.iba.repository.InterBankTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InterBankTransactionService {

    private final InterBankTransactionRepository repository;
    private final OtpService otpService;
    private final BeneficiaryService beneficiaryService;
    private final AccountService accountService;

    public InterBankTransaction initiateTransaction(InterBankTransactionRequest request) {
        // Step 1: Validate OTP
        otpService.validateOtp(request.getValidateOtpRequest());

        // Step 2: Get Beneficiary
        Beneficiary beneficiary = beneficiaryService.getBeneficiaryById(request.getBeneficiaryId());

        // Step 3: Get Customer's First Account (fromAccount)
        List<AccountDto> accounts = accountService.getAllAccountsByCustomerId(request.getCustomerId());
        if (accounts.isEmpty()) {
            throw new IllegalArgumentException("No account found for customer: " + request.getCustomerId());
        }
        AccountDto fromAccount = accounts.get(0); // defaulting to first account

        // Step 4: Balance validation
        if (fromAccount.getBalance() < request.getAmount()) {
            throw new IllegalArgumentException("Insufficient balance. Available: " + fromAccount.getBalance() + ", Required: " + request.getAmount());
        }

        // Step 5: Build transaction
        InterBankTransaction transaction = InterBankTransaction.builder()
                .customerId(request.getCustomerId())
                .beneficiaryId(beneficiary.getId())
                .fromAccount(fromAccount.getAccountNumber())
                .toAccount(beneficiary.getAccountNumber())
                .amount(request.getAmount())
                .status(TransactionStatus.PENDING)
                .transactionType(request.getType())
                .build();

        return repository.save(transaction);
    }

    public InterBankTransaction completeTransaction(String id) {
        InterBankTransaction tx = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found with ID: " + id));

        tx.setCompletedAt(LocalDateTime.now());
        tx.setStatus(TransactionStatus.SUCCESS);
        return repository.save(tx);
    }

    public InterBankTransaction getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found with ID: " + id));
    }

    public List<InterBankTransaction> getAll() {
        return repository.findAll();
    }

    public void deleteById(String id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("No transaction exists with ID: " + id);
        }
        repository.deleteById(id);
    }
}
