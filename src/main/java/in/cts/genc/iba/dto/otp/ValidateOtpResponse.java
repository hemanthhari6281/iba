package in.cts.genc.iba.dto.otp;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ValidateOtpResponse {
    private boolean valid;
    private String message;
}
