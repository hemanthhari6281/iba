package in.cts.genc.iba.dto.kyc;

import in.cts.genc.iba.enums.KYCStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KYCDocumentResponse {
    
    private String id;
    private String documentType;
    private String documentNumber;
    private String documentUrl;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private KYCStatus verificationStatus;
    private String verifiedBy;
    private LocalDateTime verificationDate;
    private String verificationNotes;
    private String rejectionReason;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
