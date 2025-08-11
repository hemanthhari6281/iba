package in.cts.genc.iba.dto.auth;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResetResponse {
    private boolean isSuccess;
    private String message;
}
