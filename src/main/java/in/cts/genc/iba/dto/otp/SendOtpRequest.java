package in.cts.genc.iba.dto.otp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import in.cts.genc.iba.enums.OtpPurpose;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = false)
public class SendOtpRequest {

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email must not be blank")
    private String email;

    @NotNull(message = "Purpose must not be null")
    private OtpPurpose purpose;
}
