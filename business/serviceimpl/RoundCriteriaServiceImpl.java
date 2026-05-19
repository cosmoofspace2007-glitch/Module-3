package m3.module3.business.serviceimpl;

import lombok.RequiredArgsConstructor;
import m3.module3.business.service.RoundCriteriaService;
import m3.module3.dto.request.RoundCriteriaCreateRequest;
import m3.module3.dto.request.RoundCriteriaUpdateRequest;
import m3.module3.dto.response.RoundCriteriaDetailResponse;
import m3.module3.dto.response.RoundCriteriaResponse;
import m3.module3.entity.AssessmentRounds;
import m3.module3.entity.EvaluationCriteria;
import m3.module3.entity.RoundCriteria;
import m3.module3.mapper.RoundCriteriaMapper;
import m3.module3.repository.AssessmentRoundsRepository;
import m3.module3.repository.EvaluationCriteriaRepository;
import m3.module3.repository.RoundCriteriaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoundCriteriaServiceImpl implements RoundCriteriaService {

    private final RoundCriteriaRepository roundCriteriaRepository;
    private final RoundCriteriaMapper roundCriteriaMapper;
    private final AssessmentRoundsRepository assessmentRoundsRepository;
    private final EvaluationCriteriaRepository evaluationCriteriaRepository;

    @Override
    public List<RoundCriteriaResponse> getRoundCriteriaByRoundId(Integer roundId) {

        List<RoundCriteria> roundCriteriaList =
                roundCriteriaRepository.findByAssessmentRound_RoundId(roundId);

        return roundCriteriaList.stream()
                .map(roundCriteriaMapper::toRespone)
                .toList();
    }


    @Override
    public RoundCriteriaDetailResponse getRoundCriteriaById(Integer roundCriteriaId) {

        RoundCriteria roundCriteria = roundCriteriaRepository.findById(roundCriteriaId)
                .orElseThrow(() -> new RuntimeException("Round criteria not found"));

        return RoundCriteriaDetailResponse.builder()
                .roundCriteriaId(roundCriteria.getRoundCriteriaId())
                .roundId(roundCriteria.getAssessmentRound().getRoundId())
                .roundName(roundCriteria.getAssessmentRound().getRoundName())
                .criterionId(roundCriteria.getEvaluationCriteria().getCriterionId())
                .criterionName(roundCriteria.getEvaluationCriteria().getCriterionName())
                .weight(roundCriteria.getWeight())
                .createdAt(roundCriteria.getCreatedAt())
                .updatedAt(roundCriteria.getUpdatedAt())
                .build();
    }


    @Override
    public RoundCriteriaResponse createRoundCriteria(RoundCriteriaCreateRequest request)
    {
        boolean exists = roundCriteriaRepository
                .existsByAssessmentRound_RoundIdAndEvaluationCriteria_CriterionId(
                        request.getRoundId(),
                        request.getCriterionId()
                );

        if (exists)
        {
            throw new RuntimeException("Criterion already exists in this round");
        }

        AssessmentRounds assessmentRound =
                assessmentRoundsRepository.findById(request.getRoundId())
                        .orElseThrow(() -> new RuntimeException("Assessment round not found"));

        EvaluationCriteria evaluationCriteria =
                evaluationCriteriaRepository.findById(request.getCriterionId())
                        .orElseThrow(() -> new RuntimeException("Evaluation criterion not found"));

        RoundCriteria roundCriteria = new RoundCriteria();

        roundCriteria.setAssessmentRound(assessmentRound);
        roundCriteria.setEvaluationCriteria(evaluationCriteria);
        roundCriteria.setWeight(request.getWeight());
        roundCriteria.setCreatedAt(LocalDateTime.now());
        roundCriteria.setUpdatedAt(LocalDateTime.now());

        RoundCriteria savedRoundCriteria = roundCriteriaRepository.save(roundCriteria);

        return roundCriteriaMapper.toRespone(savedRoundCriteria);
    }


    @Override
    public RoundCriteriaResponse updateRoundCriteria(
            Integer roundCriteriaId,
            RoundCriteriaUpdateRequest request
    ) {

        RoundCriteria roundCriteria =
                roundCriteriaRepository.findById(roundCriteriaId)
                        .orElseThrow(() ->
                                new RuntimeException("Round criteria not found"));

        roundCriteria.setWeight(request.getWeight());
        roundCriteria.setUpdatedAt(LocalDateTime.now());

        RoundCriteria updatedRoundCriteria =
                roundCriteriaRepository.save(roundCriteria);

        return roundCriteriaMapper.toRespone(updatedRoundCriteria);
    }


    @Override
    public void deleteRoundCriteria(Integer roundCriteriaId) {

        RoundCriteria roundCriteria = roundCriteriaRepository.findById(roundCriteriaId)
                        .orElseThrow(() -> new RuntimeException("Round criteria not found"));

        roundCriteriaRepository.delete(roundCriteria);
    }

}
