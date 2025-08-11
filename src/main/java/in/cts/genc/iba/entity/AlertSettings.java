package in.cts.genc.iba.entity;

import in.cts.genc.iba.enums.AlertType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "alert_settings")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlertSettings {
    
    @Id
    @Column(length = 36)
    private String id;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private Users user;
    
    // Transaction Alerts
    @Column(name = "transaction_alerts_enabled", nullable = false)
    @Builder.Default
    private Boolean transactionAlertsEnabled = true;
    
    @Column(name = "transaction_alert_threshold")
    @Builder.Default
    private Double transactionAlertThreshold = 1000.0;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_alert_type")
    @Builder.Default
    private AlertType transactionAlertType = AlertType.EMAIL;
    
    // Login Alerts
    @Column(name = "login_alerts_enabled", nullable = false)
    @Builder.Default
    private Boolean loginAlertsEnabled = true;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "login_alert_type")
    @Builder.Default
    private AlertType loginAlertType = AlertType.EMAIL;
    
    // Account Balance Alerts
    @Column(name = "balance_alerts_enabled", nullable = false)
    @Builder.Default
    private Boolean balanceAlertsEnabled = false;
    
    @Column(name = "minimum_balance_threshold")
    @Builder.Default
    private Double minimumBalanceThreshold = 100.0;
    
    // Security Alerts
    @Column(name = "security_alerts_enabled", nullable = false)
    @Builder.Default
    private Boolean securityAlertsEnabled = true;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "security_alert_type")
    @Builder.Default
    private AlertType securityAlertType = AlertType.EMAIL;
    
    // Promotional Alerts
    @Column(name = "promotional_alerts_enabled", nullable = false)
    @Builder.Default
    private Boolean promotionalAlertsEnabled = false;
    
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    public void generateId() {
        if (this.id == null) {
            this.id = java.util.UUID.randomUUID().toString();
        }
    }
}
