package in.cts.genc.iba.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "login_history")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginHistory {
    
    @Id
    @Column(length = 36)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private Users user;
    
    @Column(name = "ip_address", length = 45)
    private String ipAddress; // Support IPv4 and IPv6
    
    @Column(name = "user_agent", length = 500)
    private String userAgent;
    
    @Column(name = "device_info", length = 200)
    private String deviceInfo;
    
    @Column(name = "location", length = 100)
    private String location; // City, Country
    
    @Column(name = "login_status", length = 20)
    private String loginStatus; // SUCCESS, FAILED, BLOCKED
    
    @Column(name = "failure_reason", length = 100)
    private String failureReason; // Invalid credentials, Account locked, etc.
    
    @Column(name = "session_duration")
    private Long sessionDuration; // In minutes
    
    @Column(name = "logout_time")
    private LocalDateTime logoutTime;
    
    @CreationTimestamp
    @Column(name = "login_time")
    private LocalDateTime loginTime;
    
    @PrePersist
    public void generateId() {
        if (this.id == null) {
            this.id = java.util.UUID.randomUUID().toString();
        }
    }
}
