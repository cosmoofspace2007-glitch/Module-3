package m3.module3.mapper;

import m3.module3.dto.response.EvaluationCriteriaResponse;
import m3.module3.entity.EvaluationCriteria;
import org.springframework.stereotype.Component;

@Component
public class EvaluationCriteriaMapper {
    public EvaluationCriteriaResponse ToResponse(EvaluationCriteria criteria)
    {
        return EvaluationCriteriaResponse.builder()
                .criterionId(criteria.getCriterionId())
                .criterionName(criteria.getCriterionName())
                .description(criteria.getDescription())
                .maxScore(criteria.getMaxScore())
                .createdAt(criteria.getCreatedAt())
                .updatedAt(criteria.getUpdatedAt())
                .build();
    }
}
