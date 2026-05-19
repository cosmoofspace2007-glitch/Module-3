package m3.module3.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import m3.module3.entity.Enum.AssignmentStatus;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InternshipAssignmentResponse {
    private Integer assignmentId;
    private Integer studentId;
    private String studentName;
    private Integer mentorId;
    private String mentorName;
    private Integer phaseId;
    private String phaseName;
    private LocalDateTime assignedDate;
    private AssignmentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
