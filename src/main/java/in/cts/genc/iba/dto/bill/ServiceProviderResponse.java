package in.cts.genc.iba.dto.bill;

import in.cts.genc.iba.enums.BillType;
import in.cts.genc.iba.enums.ServiceProviderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceProviderResponse {

    private String id;
    private String name;
    private BillType billType;
    private String providerCode;
    private String logoUrl;
    private Double minAmount;
    private Double maxAmount;
    private Double processingFee;
    private ServiceProviderStatus status;
    private String customerCareNumber;
    private String websiteUrl;
    private String description;
}
