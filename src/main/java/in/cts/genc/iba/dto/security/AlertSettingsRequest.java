package in.cts.genc.iba.dto.security;

import in.cts.genc.iba.enums.AlertType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlertSettingsRequest {
    
    private Boolean transactionAlertsEnabled;
    private Double transactionAlertThreshold;
    private AlertType transactionAlertType;
    
    private Boolean loginAlertsEnabled;
    private AlertType loginAlertType;
    
    private Boolean balanceAlertsEnabled;
    private Double minimumBalanceThreshold;
    
    private Boolean securityAlertsEnabled;
    private AlertType securityAlertType;
    
    private Boolean promotionalAlertsEnabled;
}
