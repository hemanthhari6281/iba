package in.cts.genc.iba.dto.otp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import in.cts.genc.iba.enums.OtpPurpose;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = false)
public class ValidateOtpRequest {

    @NotNull(message = "OTP ID must not be null")
    private String otpId;

    @NotBlank(message = "OTP Code must not be blank")
    private String otpCode;
}
