package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.Notification;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, String> {
    
    List<Notification> findByUserOrderByCreatedAtDesc(Users user);
    
    List<Notification> findByUserAndStatusOrderByCreatedAtDesc(Users user, NotificationStatus status);
    
    @Query("SELECT n FROM Notification n WHERE n.user = :user AND n.status = 'SENT' ORDER BY n.createdAt DESC")
    List<Notification> findUnreadNotificationsByUser(@Param("user") Users user);
    
    @Query("SELECT COUNT(n) FROM Notification n WHERE n.user = :user AND n.status = 'SENT'")
    Long countUnreadNotificationsByUser(@Param("user") Users user);
    
    List<Notification> findByUserAndCreatedAtBetweenOrderByCreatedAtDesc(
        Users user, LocalDateTime startDate, LocalDateTime endDate);
    
    void deleteByUserAndCreatedAtBefore(Users user, LocalDateTime cutoffDate);
}
