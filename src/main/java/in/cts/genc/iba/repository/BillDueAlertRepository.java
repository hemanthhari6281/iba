package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.BillDueAlert;
import in.cts.genc.iba.entity.ServiceProvider;
import in.cts.genc.iba.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BillDueAlertRepository extends JpaRepository<BillDueAlert, String> {
    
    List<BillDueAlert> findByUserOrderByDueDateAsc(Users user);
    
    List<BillDueAlert> findByUserAndIsSentFalse(Users user);
    
    @Query("SELECT bda FROM BillDueAlert bda WHERE bda.isSent = false AND bda.dueDate BETWEEN :startDate AND :endDate")
    List<BillDueAlert> findUnsentAlertsByDateRange(@Param("startDate") LocalDate startDate, 
                                                   @Param("endDate") LocalDate endDate);
    
    List<BillDueAlert> findByUserAndServiceProviderAndConsumerNumber(Users user, 
                                                                    ServiceProvider serviceProvider, 
                                                                    String consumerNumber);
    
    @Query("SELECT bda FROM BillDueAlert bda WHERE bda.user = :user AND bda.dueDate >= :currentDate ORDER BY bda.dueDate ASC")
    List<BillDueAlert> findUpcomingAlertsByUser(@Param("user") Users user, 
                                               @Param("currentDate") LocalDate currentDate);
}
