package m3.module3.business.service;

import m3.module3.dto.request.InternshipAssignmentCreateRequest;
import m3.module3.dto.request.UpdateAssignmentStatusRequest;
import m3.module3.dto.response.InternshipAssignmentResponse;

import java.util.List;

public interface InternshipAssignmentsService {

    List<InternshipAssignmentResponse> getAssignments(String role, Integer userId);
    InternshipAssignmentResponse getAssignmentById(Integer assignmentId, String role, Integer userId);
    InternshipAssignmentResponse createAssignment(InternshipAssignmentCreateRequest request);
    InternshipAssignmentResponse updateAssignmentStatus(Integer assignmentId, UpdateAssignmentStatusRequest request);
}
