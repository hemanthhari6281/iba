package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.BillPayment;
import in.cts.genc.iba.entity.ServiceProvider;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.enums.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BillPaymentRepository extends JpaRepository<BillPayment, String> {
    
    List<BillPayment> findByUserOrderByCreatedAtDesc(Users user);
    
    Page<BillPayment> findByUserOrderByCreatedAtDesc(Users user, Pageable pageable);
    
    List<BillPayment> findByUserAndStatus(Users user, PaymentStatus status);
    
    List<BillPayment> findByUserAndServiceProvider(Users user, ServiceProvider serviceProvider);
    
    Optional<BillPayment> findByTransactionReference(String transactionReference);
    
    @Query("SELECT bp FROM BillPayment bp WHERE bp.user = :user AND bp.createdAt BETWEEN :startDate AND :endDate ORDER BY bp.createdAt DESC")
    List<BillPayment> findByUserAndDateRange(@Param("user") Users user, 
                                           @Param("startDate") LocalDateTime startDate, 
                                           @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT SUM(bp.totalAmount) FROM BillPayment bp WHERE bp.user = :user AND bp.status = 'SUCCESS' AND bp.createdAt BETWEEN :startDate AND :endDate")
    Double getTotalAmountByUserAndDateRange(@Param("user") Users user, 
                                          @Param("startDate") LocalDateTime startDate, 
                                          @Param("endDate") LocalDateTime endDate);
}
