package in.cts.genc.iba.dto.beneficiary;

import java.util.UUID;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeneficiaryDto {
    private UUID id;
    private UUID customerId;
    private String name;
    private String accountName;
    private String bankName;
    private String ifsc;
}
