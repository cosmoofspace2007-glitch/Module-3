package m3.module3.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import m3.module3.entity.Enum.AssignmentStatus;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "internship_assignments",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"student_id", "phase_id"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InternshipAssignments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer assignmentId;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Students student;

    @ManyToOne
    @JoinColumn(name = "mentor_id", nullable = false)
    private Mentors mentor;

    @ManyToOne
    @JoinColumn(name = "phase_id", nullable = false)
    private InternshipPhases internshipPhase;

    private LocalDateTime assignedDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssignmentStatus status = AssignmentStatus.PENDING;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
