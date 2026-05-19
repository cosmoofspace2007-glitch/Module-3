package m3.module3.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class EvaluationCriteriaResponse {

    private Integer criterionId;

    private String criterionName;

    private String description;

    private BigDecimal maxScore;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
