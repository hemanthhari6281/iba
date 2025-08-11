package in.cts.genc.iba.dto.bill;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RechargeRequest {

    @NotBlank(message = "Mobile number is required")
    private String mobileNumber;

    @NotBlank(message = "Service provider ID is required")
    private String serviceProviderId;

    @Positive(message = "Amount must be positive")
    private Double amount;

    private String accountToDebit;

    private String remarks;
}
