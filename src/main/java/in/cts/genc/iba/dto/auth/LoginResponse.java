package in.cts.genc.iba.dto.auth;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    private boolean isSuccess;
    private String userId;
    private String token;
    private String message;
}
