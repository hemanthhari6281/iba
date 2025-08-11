package in.cts.genc.iba.dto.account;

import in.cts.genc.iba.enums.AccountType;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountCreationRequest {
    @NotNull
    private String userId;

    @NotNull
    private AccountType accountType;

    @NotNull
    private double initialDeposit;
}
