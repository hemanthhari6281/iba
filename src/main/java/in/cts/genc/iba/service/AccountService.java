package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.account.AccountCreationRequest;
import in.cts.genc.iba.dto.account.AccountDto;
import in.cts.genc.iba.entity.Account;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.exception.AccountNotFoundException;
import in.cts.genc.iba.exception.UserNotFoundException;
import in.cts.genc.iba.repository.AccountRepository;
import in.cts.genc.iba.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UsersRepository usersRepository;
    private static final String CTSB_IFSC = "CTSB0001";

    public AccountDto add(AccountCreationRequest request) {
        Users user = usersRepository.findById(request.getUserId())
                .orElseThrow(() -> new UserNotFoundException("UserId" , request.getUserId()));

        Account account = Account.builder()
                .id(UUID.randomUUID().toString())
                .user(user)
                .accountNumber(generateAccountNumber())
                .ifsc(CTSB_IFSC)
                .type(request.getAccountType())
                .balance(request.getInitialDeposit())
                .createdAt(LocalDateTime.now())
                .build();

        accountRepository.save(account);

        return toDto(account);
    }

    public AccountDto getAccountById(String id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with ID: " + id));
        return toDto(account);
    }

    public List<AccountDto> getAllAccountsByCustomerId(String userId) {
        if (!usersRepository.existsById(userId)) {
            throw new UserNotFoundException("userId" , userId);
        }

        List<Account> accounts = accountRepository.findAllByUserId(userId);
        return accounts.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<AccountDto> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private String generateAccountNumber() {
        String number;
        do {
            long n = 1000000000L + (long)(Math.random() * 9000000000L);
            number = String.valueOf(n);
        } while (accountRepository.existsByAccountNumber(number));
        return number;
    }

    private AccountDto toDto(Account account) {
        return AccountDto.builder()
                .id(account.getId())
                .userId(account.getUser().getId())
                .accountNumber(account.getAccountNumber())
                .ifsc(account.getIfsc())
                .type(account.getType())
                .balance(account.getBalance())
                .createdAt(account.getCreatedAt())
                .build();
    }
}
