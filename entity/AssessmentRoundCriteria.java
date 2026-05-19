package m3.module3.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "assessment_round_criteria")
@Getter
@Setter
public class AssessmentRoundCriteria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "round_id", nullable = false)
    private AssessmentRounds assessmentRound;

    @ManyToOne
    @JoinColumn(name = "criterion_id", nullable = false)
    private EvaluationCriteria evaluationCriteria;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal weight;
}
