package m3.module3.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InternshipAssignmentCreateRequest {

    @NotNull(message = "Student ID is required")
    private Integer studentId;

    @NotNull(message = "Mentor ID is required")
    private Integer mentorId;

    @NotNull(message = "Phase ID is required")
    private Integer phaseId;
}
