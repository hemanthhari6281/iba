package in.cts.genc.iba.dto.auth;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import in.cts.genc.iba.dto.otp.ValidateOtpRequest;
import jakarta.validation.Valid;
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
public class ResetRequest {

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email must not be blank")
    private String email;

    @NotBlank(message = "New password must not be blank")
    private String newPassword;

    @NotNull
    @Valid
    private ValidateOtpRequest validateOtpRequest;
}
