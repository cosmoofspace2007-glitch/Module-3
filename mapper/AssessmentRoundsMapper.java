package m3.module3.mapper;
import m3.module3.dto.response.AssessmentRoundsResponse;
import m3.module3.entity.AssessmentRounds;
import org.springframework.stereotype.Component;

@Component
public class AssessmentRoundsMapper {
    public AssessmentRoundsResponse ToResponse(AssessmentRounds round)
    {
        return AssessmentRoundsResponse.builder()
                .roundId(round.getRoundId())
                .phaseId(round.getInternshipPhase().getPhaseId())
                .phaseName(round.getInternshipPhase().getPhaseName())
                .roundName(round.getRoundName())
                .startDate(round.getStartDate())
                .endDate(round.getEndDate())
                .description(round.getDescription())
                .isActive(round.getIsActive())
                .createdAt(round.getCreatedAt())
                .updatedAt(round.getUpdatedAt())
                .build();
    }
}
