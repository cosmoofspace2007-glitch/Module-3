package m3.module3.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class EvaluationCriteriaUpdateRequest {

    @NotBlank
    private String criterionName;

    private String description;

    @NotNull(message = "Max score is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Max score must be greater than 0")
    @Digits(integer = 3, fraction = 2,
            message = "Invalid max score format")
    private BigDecimal maxScore;
}
