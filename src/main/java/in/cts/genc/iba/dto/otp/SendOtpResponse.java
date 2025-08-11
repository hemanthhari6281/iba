package in.cts.genc.iba.dto.otp;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SendOtpResponse {
    private String otpId;
    private String message;
}
