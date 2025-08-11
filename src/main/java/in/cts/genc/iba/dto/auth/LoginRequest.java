package in.cts.genc.iba.dto.auth;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import in.cts.genc.iba.dto.otp.ValidateOtpRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginRequest {

    @NotBlank(message = "Username must not be blank")
    private String username;

    @NotBlank(message = "Password must not be blank")
    private String password;

    @NotNull
    @Valid
    private ValidateOtpRequest validateOtpRequest;
}
