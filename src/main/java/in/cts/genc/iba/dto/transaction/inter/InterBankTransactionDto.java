package in.cts.genc.iba.dto.transaction.inter;

import in.cts.genc.iba.enums.InterBankTransactionType;
import in.cts.genc.iba.enums.TransactionStatus;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InterBankTransactionDto {
    private UUID id;
    private UUID customerId;
    private String fromAccount;
    private String toAccount;
    private double amount;
    private InterBankTransactionType type;
    private UUID beneficiaryId;
    private TransactionStatus status;
    private LocalDateTime initiatedAt;
    private LocalDateTime completedAt;
}
