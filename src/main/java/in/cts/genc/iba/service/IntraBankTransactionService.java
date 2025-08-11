package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.otp.ValidateOtpRequest;
import in.cts.genc.iba.dto.transaction.intra.IntraBankTransactionRequest;
import in.cts.genc.iba.entity.*;
import in.cts.genc.iba.enums.TransactionStatus;
import in.cts.genc.iba.exception.AccountNotFoundException;
import in.cts.genc.iba.exception.BeneficiaryNotFoundException;
import in.cts.genc.iba.exception.InvalidTransactionException;
import in.cts.genc.iba.repository.AccountRepository;
import in.cts.genc.iba.repository.BeneficiaryRepository;
import in.cts.genc.iba.repository.IntraBankTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IntraBankTransactionService {

    private final BeneficiaryRepository beneficiaryRepository;
    private final IntraBankTransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final OtpService otpService;

    private static final double MAX_TRANSACTION_LIMIT = 200000.0;
    private static final String REQUIRED_BANK_NAME = "CTS Bank";

    @Transactional
    public IntraBankTransaction transfer(IntraBankTransactionRequest request) {

        // Step 1: Validate OTP
        otpService.validateOtp(
                ValidateOtpRequest.builder()
                        .otpId(request.getValidateOtpRequest().getOtpId())
                        .otpCode(request.getValidateOtpRequest().getOtpCode())
                        .build()
        );

        // Step 2: Validate transaction amount
        validateAmount(request.getAmount());

        // Step 3: Validate beneficiary
        Beneficiary beneficiary = getAndValidateBeneficiary(request.getBeneficiaryId());

        // Step 4: Validate sender account and balance
        Account senderAccount = getSenderAccountWithBalanceCheck(request.getCustomerId(), request.getAmount());

        // Step 5: Deduct balance
        deductAmount(senderAccount, request.getAmount());

        // Step 6: Create and save transaction
        IntraBankTransaction transaction = createTransaction(request, beneficiary, senderAccount);

        return transactionRepository.save(transaction);
    }

    public List<IntraBankTransaction> getAllTransactionsByUserId(String customerId) {
        return transactionRepository.findAllByCustomerId(customerId);
    }

    // ======= PRIVATE HELPERS =======

    private void validateAmount(double amount) {
        if (amount <= 0 || amount > MAX_TRANSACTION_LIMIT) {
            throw new InvalidTransactionException("Amount must be > 0 and ≤ ₹2,00,000");
        }
    }

    private Beneficiary getAndValidateBeneficiary(String beneficiaryId) {
        Beneficiary beneficiary = beneficiaryRepository.findById(beneficiaryId)
                .orElseThrow(() -> new BeneficiaryNotFoundException("Beneficiary not found"));

        if (!REQUIRED_BANK_NAME.equals(beneficiary.getBankName())) {
            throw new InvalidTransactionException("Beneficiary bank must be CTS Bank");
        }

        return beneficiary;
    }

    private Account getSenderAccountWithBalanceCheck(String customerId, double amount) {
        List<Account> accounts = accountRepository.findAllByUserId(customerId);
        if (accounts.isEmpty()) {
            throw new AccountNotFoundException("No account found for customer ID: " + customerId);
        }

        Account account = accounts.get(0); // enhancement: allow user to select specific account

        if (account.getBalance() < amount) {
            throw new InvalidTransactionException("Insufficient balance");
        }

        return account;
    }

    private void deductAmount(Account senderAccount, double amount) {
        senderAccount.setBalance(senderAccount.getBalance() - amount);
        accountRepository.save(senderAccount);
    }

    private IntraBankTransaction createTransaction(IntraBankTransactionRequest request, Beneficiary beneficiary, Account senderAccount) {
        return IntraBankTransaction.builder()
                .customerId(request.getCustomerId())
                .beneficiaryId(beneficiary.getId())
                .fromAccount(senderAccount.getAccountNumber())
                .toAccount(beneficiary.getAccountNumber())
                .amount(request.getAmount())
                .status(TransactionStatus.SUCCESS)
                .completedAt(LocalDateTime.now())
                .build();
    }
}
