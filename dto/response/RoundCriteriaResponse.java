package m3.module3.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoundCriteriaResponse {

    private Integer roundCriteriaId;

    private Integer roundId;

    private Integer criterionId;

    private String criterionName;

    private BigDecimal weight;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
