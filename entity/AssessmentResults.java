package m3.module3.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "assessment_results", uniqueConstraints = {@UniqueConstraint(columnNames = {"assignment_id", "round_id", "criterion_id"})})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentResults {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer resultId;

    @ManyToOne
    @JoinColumn(name = "assignment_id", nullable = false)
    private InternshipAssignments internshipAssignment;

    @ManyToOne
    @JoinColumn(name = "round_id", nullable = false)
    private AssessmentRounds assessmentRound;

    @ManyToOne
    @JoinColumn(name = "criterion_id", nullable = false)
    private EvaluationCriteria evaluationCriteria;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal score;

    @Column(columnDefinition = "TEXT")
    private String comments;

    @ManyToOne
    @JoinColumn(name = "evaluated_by", nullable = false)
    private Users evaluatedBy;

    private LocalDateTime evaluationDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
