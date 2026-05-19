package m3.module3.mapper;

import m3.module3.dto.response.RoundCriteriaResponse;
import m3.module3.entity.RoundCriteria;
import org.springframework.stereotype.Component;

@Component
public class RoundCriteriaMapper {
    public RoundCriteriaResponse toRespone(RoundCriteria round)
    {
        return RoundCriteriaResponse.builder()
                .roundCriteriaId(round.getRoundCriteriaId())
                .roundId(round.getAssessmentRound().getRoundId())
                .criterionId(round.getEvaluationCriteria().getCriterionId())
                .criterionName(round.getEvaluationCriteria().getCriterionName())
                .weight(round.getWeight())
                .createdAt(round.getCreatedAt())
                .updatedAt(round.getUpdatedAt())
                .build();
    }
}
