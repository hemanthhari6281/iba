package in.cts.genc.iba.dto.bill;

import in.cts.genc.iba.enums.AutoPaymentFrequency;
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
public class AutoPaymentResponse {

    private String id;
    private String serviceProviderName;
    private String serviceProviderCode;
    private String consumerNumber;
    private Double maxAmount;
    private AutoPaymentFrequency frequency;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate nextPaymentDate;
    private String accountToDebit;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
