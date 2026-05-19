package m3.module3.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RoundCriteriaCreateRequest {

    @NotNull(message = "Round ID is required")
    private Integer roundId;

    @NotNull(message = "Criterion ID is required")
    private Integer criterionId;

    @NotNull(message = "Weight is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Weight must be greater than 0")
    private BigDecimal weight;
}