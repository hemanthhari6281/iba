package in.cts.genc.iba.entity;

import in.cts.genc.iba.enums.KYCStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "kyc_documents")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KYCDocument {
    
    @Id
    @Column(length = 36)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private Users user;
    
    @Column(name = "document_type", nullable = false, length = 50)
    private String documentType; // AADHAAR, PAN, PASSPORT, DRIVING_LICENSE
    
    @Column(name = "document_number", nullable = false, length = 50)
    private String documentNumber;
    
    @Column(name = "document_url", length = 255)
    private String documentUrl; // Path to uploaded document
    
    @Column(name = "issue_date")
    private LocalDate issueDate;
    
    @Column(name = "expiry_date")
    private LocalDate expiryDate;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", nullable = false)
    @Builder.Default
    private KYCStatus verificationStatus = KYCStatus.PENDING;
    
    @Column(name = "verified_by", length = 36)
    private String verifiedBy; // Admin/Officer ID
    
    @Column(name = "verification_date")
    private LocalDateTime verificationDate;
    
    @Column(name = "verification_notes", length = 500)
    private String verificationNotes;
    
    @Column(name = "rejection_reason", length = 200)
    private String rejectionReason;
    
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
