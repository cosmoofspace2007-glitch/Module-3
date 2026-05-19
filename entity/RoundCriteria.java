package m3.module3.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "round_criteria",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"round_id", "criterion_id"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RoundCriteria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer roundCriteriaId;

    @ManyToOne
    @JoinColumn(name = "round_id", nullable = false)
    private AssessmentRounds assessmentRound;

    @ManyToOne
    @JoinColumn(name = "criterion_id", nullable = false)
    private EvaluationCriteria evaluationCriteria;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal weight;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
