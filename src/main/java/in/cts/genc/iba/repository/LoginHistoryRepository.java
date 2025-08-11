package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.LoginHistory;
import in.cts.genc.iba.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LoginHistoryRepository extends JpaRepository<LoginHistory, String> {
    
    List<LoginHistory> findByUserOrderByLoginTimeDesc(Users user);
    
    List<LoginHistory> findByUserAndLoginStatusOrderByLoginTimeDesc(Users user, String loginStatus);
    
    @Query("SELECT lh FROM LoginHistory lh WHERE lh.user = :user AND lh.loginTime BETWEEN :startDate AND :endDate ORDER BY lh.loginTime DESC")
    List<LoginHistory> findByUserAndDateRange(@Param("user") Users user, 
                                             @Param("startDate") LocalDateTime startDate, 
                                             @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT lh FROM LoginHistory lh WHERE lh.user = :user AND lh.ipAddress = :ipAddress ORDER BY lh.loginTime DESC")
    List<LoginHistory> findByUserAndIpAddress(@Param("user") Users user, @Param("ipAddress") String ipAddress);
    
    @Query("SELECT COUNT(lh) FROM LoginHistory lh WHERE lh.user = :user AND lh.loginStatus = 'FAILED' AND lh.loginTime > :since")
    Long countFailedLoginAttemptsSince(@Param("user") Users user, @Param("since") LocalDateTime since);
}
