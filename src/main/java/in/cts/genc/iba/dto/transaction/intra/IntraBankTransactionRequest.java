package in.cts.genc.iba.dto.transaction.intra;

import in.cts.genc.iba.dto.otp.ValidateOtpRequest;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntraBankTransactionRequest {
    private String customerId;
    private String beneficiaryId;
    private double amount;
    private ValidateOtpRequest validateOtpRequest;
}