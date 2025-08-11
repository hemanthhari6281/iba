package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.AutoPayment;
import in.cts.genc.iba.entity.ServiceProvider;
import in.cts.genc.iba.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AutoPaymentRepository extends JpaRepository<AutoPayment, String> {
    
    List<AutoPayment> findByUserAndIsActiveTrue(Users user);
    
    List<AutoPayment> findByUser(Users user);
    
    List<AutoPayment> findByUserAndServiceProvider(Users user, ServiceProvider serviceProvider);
    
    @Query("SELECT ap FROM AutoPayment ap WHERE ap.isActive = true AND ap.nextPaymentDate <= :date")
    List<AutoPayment> findDueAutoPayments(@Param("date") LocalDate date);
    
    @Query("SELECT ap FROM AutoPayment ap WHERE ap.user = :user AND ap.serviceProvider = :serviceProvider AND ap.consumerNumber = :consumerNumber AND ap.isActive = true")
    List<AutoPayment> findActiveAutoPaymentByUserAndProviderAndConsumer(@Param("user") Users user, 
                                                                       @Param("serviceProvider") ServiceProvider serviceProvider,
                                                                       @Param("consumerNumber") String consumerNumber);
}
