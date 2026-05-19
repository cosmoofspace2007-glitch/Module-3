package m3.module3.business.service;

import m3.module3.dto.request.AssessmentRoundUpdateRequest;
import m3.module3.dto.request.AssessmentRoundsCreateRequest;
import m3.module3.dto.request.RoundCriteriaCreateRequest;
import m3.module3.dto.response.AssessmentRoundsResponse;
import m3.module3.dto.response.RoundCriteriaResponse;

import java.util.List;

public interface AssessmentRoundsService {
    List<AssessmentRoundsResponse> getAllRounds(Integer phaseId);
    AssessmentRoundsResponse getRoundById(Integer roundId);
    AssessmentRoundsResponse createRound(AssessmentRoundsCreateRequest request);
    AssessmentRoundsResponse updateRound(Integer roundId, AssessmentRoundUpdateRequest request);
    void deleteRound(Integer roundId);

}
