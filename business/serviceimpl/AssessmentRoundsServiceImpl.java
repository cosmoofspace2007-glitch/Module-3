package m3.module3.business.serviceimpl;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import m3.module3.business.service.AssessmentRoundsService;
import m3.module3.config.exception.ResourceNotFoundException;
import m3.module3.dto.request.AssessmentRoundUpdateRequest;
import m3.module3.dto.request.AssessmentRoundsCreateRequest;
import m3.module3.dto.response.AssessmentRoundsCriterionResponse;
import m3.module3.dto.response.AssessmentRoundsResponse;
import m3.module3.entity.AssessmentRoundCriteria;
import m3.module3.entity.AssessmentRounds;
import m3.module3.entity.EvaluationCriteria;
import m3.module3.entity.InternshipPhases;
import m3.module3.mapper.AssessmentRoundsMapper;
import m3.module3.repository.AssessmentRoundsCriteriaRepository;
import m3.module3.repository.AssessmentRoundsRepository;
import m3.module3.repository.EvaluationCriteriaRepository;
import m3.module3.repository.InternshipPhaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssessmentRoundsServiceImpl implements AssessmentRoundsService {

    private final AssessmentRoundsRepository assessmentRoundsRepository;
    private final AssessmentRoundsMapper assessmentRoundsMapper;
    private final InternshipPhaseRepository internshipPhasesRepository;
    private final EvaluationCriteriaRepository evaluationCriteriaRepository;
    private final AssessmentRoundsCriteriaRepository assessmentRoundCriteriaRepository;

    @Override
    public List<AssessmentRoundsResponse> getAllRounds(Integer phaseId) {

        List<AssessmentRounds> rounds;
        if (phaseId != null)
        {
            rounds = assessmentRoundsRepository.findByInternshipPhase_PhaseId(phaseId);
        }
        else
        {
            rounds = assessmentRoundsRepository.findAll();
        }

        return rounds.stream()
                .map(assessmentRoundsMapper::ToResponse)
                .toList();
    }


    @Override
    public AssessmentRoundsResponse getRoundById(
            Integer roundId
    ) {

        AssessmentRounds round = assessmentRoundsRepository.findById(roundId)
                        .orElseThrow(()
                        -> new ResourceNotFoundException("Assessment round not found with id: " + roundId));

        return assessmentRoundsMapper.ToResponse(round);
    }


    @Override
    @Transactional
    public AssessmentRoundsResponse createRound(AssessmentRoundsCreateRequest request)
    {
        InternshipPhases phase = internshipPhasesRepository.findById(request.getPhaseId())
                        .orElseThrow(() -> new EntityNotFoundException("Phase not found"));

        AssessmentRounds round = new AssessmentRounds();

        round.setInternshipPhase(phase);
        round.setRoundName(request.getRoundName());
        round.setStartDate(request.getStartDate());
        round.setEndDate(request.getEndDate());
        round.setDescription(request.getDescription());
        round.setIsActive(request.getIsActive());

        AssessmentRounds savedRound = assessmentRoundsRepository.save(round);

        List<AssessmentRoundsCriterionResponse> criterionResponses = request
                .getCriteria()
                .stream()
                .map(item -> {

                            EvaluationCriteria criterion = evaluationCriteriaRepository.findById
                                    (item.getCriterionId()).orElseThrow(() -> new EntityNotFoundException("Criterion not found"));

                            AssessmentRoundCriteria arc = new AssessmentRoundCriteria();

                            arc.setAssessmentRound(savedRound);
                            arc.setEvaluationCriteria(criterion);
                            arc.setWeight(item.getWeight());

                            assessmentRoundCriteriaRepository.save(arc);

                            return AssessmentRoundsCriterionResponse.builder()
                                    .criterionId(criterion.getCriterionId())
                                    .criterionName(criterion.getCriterionName())
                                    .weight(item.getWeight())
                                    .build();
                        })
                        .toList();

        return assessmentRoundsMapper.ToResponse(savedRound);
    }


    @Override
    @Transactional
    public AssessmentRoundsResponse updateRound(Integer roundId, AssessmentRoundUpdateRequest request)
    {

        AssessmentRounds round = assessmentRoundsRepository.findById(roundId)
                .orElseThrow(() -> new EntityNotFoundException
                        (
                          "Assessment round not found with id: " + roundId
                        ));

        InternshipPhases phase = internshipPhasesRepository.findById(request.getPhaseId())
                .orElseThrow(() -> new EntityNotFoundException
                        (
                           "Internship phase not found"
                        ));

        round.setInternshipPhase(phase);
        round.setRoundName(request.getRoundName());
        round.setStartDate(request.getStartDate());
        round.setEndDate(request.getEndDate());
        round.setDescription(request.getDescription());
        round.setIsActive(request.getIsActive());

        AssessmentRounds updatedRound =
                assessmentRoundsRepository.save(round);

        assessmentRoundCriteriaRepository
                .deleteByAssessmentRound_RoundId(roundId);

        List<AssessmentRoundsCriterionResponse> criterionResponses =
                request.getCriteria()
                        .stream()
                        .map(item -> {

                            EvaluationCriteria criterion =
                                    evaluationCriteriaRepository.findById(
                                            item.getCriterionId()
                                    ).orElseThrow(() ->
                                            new EntityNotFoundException(
                                                    "Criterion not found"
                                            ));

                            AssessmentRoundCriteria arc =
                                    new AssessmentRoundCriteria();

                            arc.setAssessmentRound(updatedRound);
                            arc.setEvaluationCriteria(criterion);
                            arc.setWeight(item.getWeight());

                            assessmentRoundCriteriaRepository.save(arc);

                            return AssessmentRoundsCriterionResponse.builder()
                                    .criterionId(criterion.getCriterionId())
                                    .criterionName(criterion.getCriterionName())
                                    .weight(item.getWeight())
                                    .build();
                        })
                        .toList();

        return assessmentRoundsMapper.ToResponse(updatedRound);
    }


    @Override
    @Transactional
    public void deleteRound(Integer roundId) {

        AssessmentRounds round = assessmentRoundsRepository.findById(roundId)
                        .orElseThrow(()
                        -> new EntityNotFoundException("Assessment round not found with id: " + roundId));

        assessmentRoundCriteriaRepository.deleteByAssessmentRound_RoundId(roundId);

        assessmentRoundsRepository.delete(round);
    }
}