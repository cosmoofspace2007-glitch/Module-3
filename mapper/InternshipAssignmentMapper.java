package m3.module3.mapper;

import m3.module3.dto.response.InternshipAssignmentResponse;
import m3.module3.entity.InternshipAssignments;
import org.springframework.stereotype.Component;

@Component
public class InternshipAssignmentMapper
{
    public InternshipAssignmentResponse toRespone(InternshipAssignments assignment)
        {
            return InternshipAssignmentResponse.builder()
                    .assignmentId(assignment.getAssignmentId())
                    .studentId(assignment.getStudent().getStudentId())
                    .studentName(assignment.getStudent().getUser().getFullName())
                    .mentorId(assignment.getMentor().getMentorId())
                    .mentorName(assignment.getMentor().getUser().getFullName())
                    .phaseId(assignment.getInternshipPhase().getPhaseId())
                    .phaseName(assignment.getInternshipPhase().getPhaseName())
                    .assignedDate(assignment.getAssignedDate())
                    .status(assignment.getStatus())
                    .createdAt(assignment.getCreatedAt())
                    .updatedAt(assignment.getUpdatedAt())
                    .build();
        }
}
