package m3.module3.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AssessmentResultCreateRequest {

    @NotNull(message = "Assignment ID is required")
    private Integer assignmentId;

    @NotNull(message = "Round ID is required")
    private Integer roundId;

    @NotNull(message = "Criterion ID is required")
    private Integer criterionId;

    @NotNull(message = "Score is required")
    @DecimalMin(value = "0.0")
    @DecimalMax(value = "10.0")
    private BigDecimal score;

    private String comments;

    @NotNull(message = "Evaluator ID is required")
    private Integer evaluatedBy;
}
