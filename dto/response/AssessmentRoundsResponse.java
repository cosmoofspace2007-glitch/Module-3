package m3.module3.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
public class AssessmentRoundsResponse
{
    private Integer roundId;
    private Integer phaseId;
    private String phaseName;
    private String roundName;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
    private Boolean isActive;
    private List<AssessmentRoundsCriterionResponse> criteria;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
