package m3.module3.business.serviceimpl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.EvaluationCriteriaService;
import m3.module3.config.exception.ResourceNotFoundException;
import m3.module3.dto.request.EvaluationCriteriaCreateRequest;
import m3.module3.dto.request.EvaluationCriteriaUpdateRequest;
import m3.module3.dto.response.EvaluationCriteriaResponse;
import m3.module3.entity.EvaluationCriteria;
import m3.module3.mapper.EvaluationCriteriaMapper;
import m3.module3.repository.EvaluationCriteriaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluationCriteriaServiceImpl implements EvaluationCriteriaService {

    private final EvaluationCriteriaRepository evaluationCriteriaRepository;

    private final EvaluationCriteriaMapper evaluationCriteriaMapper;

    @Override
    public List<EvaluationCriteriaResponse> getAllCriteria() {

        List<EvaluationCriteria> criteriaList =
                evaluationCriteriaRepository.findAll();

        return criteriaList.stream()
                .map(evaluationCriteriaMapper::ToResponse)
                .toList();
    }


    @Override
    public EvaluationCriteriaResponse getCriteriaById(Integer criterionId) {

        EvaluationCriteria criteria =
                evaluationCriteriaRepository.findById(criterionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Evaluation criteria not found with id: "
                                                + criterionId
                                ));

        return evaluationCriteriaMapper.ToResponse(criteria);
    }



    @Override
    public EvaluationCriteriaResponse createCriteria(EvaluationCriteriaCreateRequest request) {

        EvaluationCriteria criteria = new EvaluationCriteria();

        criteria.setCriterionName(request.getCriterionName());
        criteria.setDescription(request.getDescription());
        criteria.setMaxScore(request.getMaxScore());
        criteria.setCreatedAt(LocalDateTime.now());
        criteria.setUpdatedAt(LocalDateTime.now());

        EvaluationCriteria savedCriteria = evaluationCriteriaRepository.save(criteria);

        return evaluationCriteriaMapper.ToResponse(savedCriteria);
    }


    @Override
    public EvaluationCriteriaResponse updateCriteria(
            Integer criterionId,
            EvaluationCriteriaUpdateRequest request
    ) {

        EvaluationCriteria criteria = evaluationCriteriaRepository.findById(criterionId)
                        .orElseThrow(() -> new EntityNotFoundException
                                ("Evaluation criteria not found with id: " + criterionId));

        criteria.setCriterionName(request.getCriterionName());
        criteria.setDescription(request.getDescription());
        criteria.setMaxScore(request.getMaxScore());

        criteria.setUpdatedAt(LocalDateTime.now());

        EvaluationCriteria updatedCriteria = evaluationCriteriaRepository.save(criteria);

        return evaluationCriteriaMapper.ToResponse(updatedCriteria);
    }


    @Override
    public void deleteCriteria(Integer criterionId) {

        EvaluationCriteria criteria =
                evaluationCriteriaRepository.findById(criterionId)
                        .orElseThrow(() ->
                                new EntityNotFoundException(
                                        "Evaluation criteria not found with id: "
                                                + criterionId
                                ));

        evaluationCriteriaRepository.delete(criteria);
    }
}