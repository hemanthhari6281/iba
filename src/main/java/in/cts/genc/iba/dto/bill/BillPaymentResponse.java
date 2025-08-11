package in.cts.genc.iba.dto.bill;

import in.cts.genc.iba.enums.PaymentStatus;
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
public class BillPaymentResponse {

    private String id;
    private String serviceProviderName;
    private String serviceProviderCode;
    private String consumerNumber;
    private Double billAmount;
    private Double convenienceFee;
    private Double totalAmount;
    private PaymentStatus status;
    private String transactionReference;
    private String providerReference;
    private LocalDate billDueDate;
    private LocalDateTime paymentDate;
    private String accountDebited;
    private String remarks;
    private LocalDateTime createdAt;
}
