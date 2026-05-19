package m3.module3.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class AssessmentRoundsCreateRequest {

    @NotNull(message = "Phase id is required")
    private Integer phaseId;

    @NotBlank(message = "Round name is required")
    private String roundName;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    private String description;

    private Boolean isActive = true;

    @Valid
    @NotEmpty(message = "Criteria list cannot be empty")
    private List<AssessmentRoundsCriterionRequest> criteria;
}