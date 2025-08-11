package in.cts.genc.iba.dto.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SecurityQuestionRequest {
    
    @NotBlank(message = "Question is required")
    @Size(max = 200, message = "Question must not exceed 200 characters")
    private String question;
    
    @NotBlank(message = "Answer is required")
    @Size(max = 100, message = "Answer must not exceed 100 characters")
    private String answer;
    
    @Builder.Default
    private Integer questionOrder = 1;
}
