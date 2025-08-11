package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, String> {
    Optional<Account> findByAccountNumber(String accountNumber);
    List<Account> findAllByUserId(String userId);
    boolean existsByAccountNumber(String accountNumber);
}
