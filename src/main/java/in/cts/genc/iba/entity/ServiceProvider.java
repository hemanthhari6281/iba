package in.cts.genc.iba.entity;

import in.cts.genc.iba.enums.BillType;
import in.cts.genc.iba.enums.ServiceProviderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "service_providers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceProvider {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "bill_type")
    private BillType billType;

    @Column(nullable = false, unique = true, name = "provider_code")
    private String providerCode;

    @Column(name = "api_endpoint")
    private String apiEndpoint;

    @Column(name = "logo_url")
    private String logoUrl;

    @Column(name = "min_amount")
    private Double minAmount;

    @Column(name = "max_amount")
    private Double maxAmount;

    @Column(name = "processing_fee")
    private Double processingFee;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ServiceProviderStatus status = ServiceProviderStatus.ACTIVE;

    @Column(name = "customer_care_number")
    private String customerCareNumber;

    @Column(name = "website_url")
    private String websiteUrl;

    @Column(length = 1000)
    private String description;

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
