package m3.module3.business.service;

import m3.module3.dto.request.RoundCriteriaCreateRequest;
import m3.module3.dto.request.RoundCriteriaUpdateRequest;
import m3.module3.dto.response.RoundCriteriaDetailResponse;
import m3.module3.dto.response.RoundCriteriaResponse;

import java.util.List;

public interface RoundCriteriaService {

    List<RoundCriteriaResponse> getRoundCriteriaByRoundId(Integer roundId);
    RoundCriteriaDetailResponse getRoundCriteriaById(Integer roundCriteriaId);
    RoundCriteriaResponse createRoundCriteria(RoundCriteriaCreateRequest request);
    RoundCriteriaResponse updateRoundCriteria(Integer roundCriteriaId, RoundCriteriaUpdateRequest request);
    void deleteRoundCriteria(Integer roundCriteriaId);
}
