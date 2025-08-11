package in.cts.genc.iba.dto.account;

import in.cts.genc.iba.enums.AccountType;

import java.time.LocalDateTime;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDto {
    private String id;
    private String userId;
    private String accountNumber;
    private String ifsc;
    private AccountType type;
    private double balance;
    private LocalDateTime createdAt;
}
