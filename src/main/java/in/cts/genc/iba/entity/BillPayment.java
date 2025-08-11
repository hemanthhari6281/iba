package in.cts.genc.iba.entity;

import in.cts.genc.iba.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bill_payments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillPayment {

    @Id
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_provider_id", nullable = false)
    private ServiceProvider serviceProvider;

    @Column(nullable = false, name = "consumer_number")
    private String consumerNumber;

    @Column(nullable = false, name = "bill_amount")
    private Double billAmount;

    @Column(name = "convenience_fee")
    private Double convenienceFee;

    @Column(nullable = false, name = "total_amount")
    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private PaymentStatus status = PaymentStatus.PENDING;

    @Column(name = "transaction_reference")
    private String transactionReference;

    @Column(name = "provider_reference")
    private String providerReference;

    @Column(name = "bill_due_date")
    private LocalDate billDueDate;

    @Column(name = "payment_date")
    private LocalDateTime paymentDate;

    @Column(name = "account_debited")
    private String accountDebited;

    @Column(length = 500)
    private String remarks;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
        }
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
