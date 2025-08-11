package in.cts.genc.iba.dto.transaction.inter;

import in.cts.genc.iba.dto.otp.ValidateOtpRequest;
import in.cts.genc.iba.enums.InterBankTransactionType;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InterBankTransactionRequest {
    private String customerId;
    private String beneficiaryId;
    private double amount;
    private InterBankTransactionType type;
    private ValidateOtpRequest validateOtpRequest;
}