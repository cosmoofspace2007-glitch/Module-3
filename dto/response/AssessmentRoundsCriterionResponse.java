package m3.module3.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class AssessmentRoundsCriterionResponse {

    private Integer criterionId;

    private String criterionName;

    private BigDecimal weight;
}
