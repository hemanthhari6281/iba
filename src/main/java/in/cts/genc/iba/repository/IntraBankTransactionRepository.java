package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.IntraBankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IntraBankTransactionRepository extends JpaRepository<IntraBankTransaction, String> {
    List<IntraBankTransaction> findAllByCustomerId(String customerId);
}
