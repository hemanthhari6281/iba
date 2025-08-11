package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.InterBankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterBankTransactionRepository extends JpaRepository<InterBankTransaction, String> {
}
