package in.cts.genc.iba.entity;

import in.cts.genc.iba.enums.InterBankTransactionType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class InterBankTransaction extends Transaction{
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private InterBankTransactionType transactionType;
}