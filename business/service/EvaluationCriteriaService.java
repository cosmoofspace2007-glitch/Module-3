package m3.module3.business.service;


import m3.module3.dto.request.EvaluationCriteriaCreateRequest;
import m3.module3.dto.request.EvaluationCriteriaUpdateRequest;
import m3.module3.dto.response.EvaluationCriteriaResponse;

import java.util.List;

public interface EvaluationCriteriaService {

    List<EvaluationCriteriaResponse> getAllCriteria();
    EvaluationCriteriaResponse getCriteriaById(Integer criterionId);
    EvaluationCriteriaResponse createCriteria(EvaluationCriteriaCreateRequest request);
    EvaluationCriteriaResponse updateCriteria(Integer criterionId, EvaluationCriteriaUpdateRequest request);
    void deleteCriteria(Integer criterionId);
}
