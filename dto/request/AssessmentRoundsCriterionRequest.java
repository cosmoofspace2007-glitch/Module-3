package m3.module3.dto.request;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class AssessmentRoundsCriterionRequest {

    @NotNull(message = "Criterion id is required")
    private Integer criterionId;

    @NotNull(message = "Weight is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Weight must be greater than 0")
    private BigDecimal weight;
}
