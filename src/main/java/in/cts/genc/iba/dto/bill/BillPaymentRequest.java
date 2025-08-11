package in.cts.genc.iba.dto.bill;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillPaymentRequest {

    @NotBlank(message = "Service provider ID is required")
    private String serviceProviderId;

    @NotBlank(message = "Consumer number is required")
    private String consumerNumber;

    @NotNull(message = "Bill amount is required")
    @Positive(message = "Bill amount must be positive")
    private Double billAmount;

    private String accountToDebit;

    private String remarks;
}
