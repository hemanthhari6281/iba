package in.cts.genc.iba.dto.bill;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillDueAlertRequest {

    @NotBlank(message = "Service provider ID is required")
    private String serviceProviderId;

    @NotBlank(message = "Consumer number is required")
    private String consumerNumber;

    @NotNull(message = "Due date is required")
    private LocalDate dueDate;

    @NotNull(message = "Bill amount is required")
    @Positive(message = "Bill amount must be positive")
    private Double billAmount;

    @NotBlank(message = "Title is required")
    private String title;

    private String message;

    @Builder.Default
    private Integer daysBeforeDue = 3;
}
