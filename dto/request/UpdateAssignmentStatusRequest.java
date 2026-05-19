package m3.module3.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import m3.module3.entity.Enum.AssignmentStatus;

@Data
public class UpdateAssignmentStatusRequest {

    @NotNull(message = "Status is required")
    private AssignmentStatus status;
}