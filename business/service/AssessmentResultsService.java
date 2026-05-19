package m3.module3.business.service;

import m3.module3.dto.request.AssessmentResultCreateRequest;
import m3.module3.dto.request.AssessmentResultUpdateRequest;
import m3.module3.dto.response.AssessmentResultResponse;

import java.util.List;

public interface AssessmentResultsService
{
    List<AssessmentResultResponse> getAssessmentResults(String role, Integer userId, Integer assignmentId);
    AssessmentResultResponse createAssessmentResult(AssessmentResultCreateRequest request);
    AssessmentResultResponse updateAssessmentResult(Integer resultId, AssessmentResultUpdateRequest request);
}
