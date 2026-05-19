package m3.module3.business.serviceimpl;

import lombok.RequiredArgsConstructor;
import m3.module3.business.service.AssessmentResultsService;
import m3.module3.business.service.AssessmentRoundsService;
import m3.module3.dto.request.AssessmentResultCreateRequest;
import m3.module3.dto.request.AssessmentResultUpdateRequest;
import m3.module3.dto.response.AssessmentResultResponse;
import m3.module3.entity.*;
import m3.module3.mapper.AssessmentResultMapper;
import m3.module3.mapper.AssessmentRoundsMapper;
import m3.module3.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssessmentResultsServiceImpl implements AssessmentResultsService {

    private final AssessmentResultsRepository assessmentResultsRepository;
    private final InternshipAssignmentsRepository internshipAssignmentsRepository;
    private final AssessmentRoundsRepository assessmentRoundsRepository;
    private final EvaluationCriteriaRepository evaluationCriteriaRepository;
    private final AssessmentResultMapper assessmentResaultMapper;
    private final UserRepository usersRepository;

    @Override
    public List<AssessmentResultResponse> getAssessmentResults(String role, Integer userId, Integer assignmentId)
    {

        List<AssessmentResults> results;

        switch (role.toUpperCase()) {

            case "ADMIN":
                if (assignmentId != null)
                {
                    results = assessmentResultsRepository.findByInternshipAssignment_AssignmentId(assignmentId);
                }
                else
                {
                    results = assessmentResultsRepository.findAll();
                }
                break;

            case "MENTOR":

                if (assignmentId != null)
                {
                    results = assessmentResultsRepository
                                    .findByInternshipAssignment_Mentor_MentorIdAndInternshipAssignment_AssignmentId
                                    (userId, assignmentId);
                }
                else
                {
                    results = assessmentResultsRepository.findByInternshipAssignment_Mentor_MentorId(userId);
                }
                break;

            case "STUDENT":

                if (assignmentId != null)
                {
                    results = assessmentResultsRepository
                                    .findByInternshipAssignment_Student_StudentIdAndInternshipAssignment_AssignmentId
                                    (userId, assignmentId);
                }
                else
                {
                    results = assessmentResultsRepository
                                    .findByInternshipAssignment_Student_StudentId(userId);
                }
                break;

            default:
                throw new RuntimeException("Invalid role");
        }

        return results.stream()
                .map(assessmentResaultMapper::toResponse)
                .toList();
    }


    @Override
    public AssessmentResultResponse createAssessmentResult(AssessmentResultCreateRequest request)
    {

        InternshipAssignments assignment = internshipAssignmentsRepository
                        .findById(request.getAssignmentId())
                        .orElseThrow(() -> new RuntimeException("Assignment not found"));

        if (!assignment.getMentor()
                .getMentorId()
                .equals(request.getEvaluatedBy()))
        {throw new RuntimeException("You are not assigned to evaluate this student");}

        boolean exists = assessmentResultsRepository
                        .existsByInternshipAssignment_AssignmentIdAndAssessmentRound_RoundIdAndEvaluationCriteria_CriterionId(
                                request.getAssignmentId(),
                                request.getRoundId(),
                                request.getCriterionId()
                        );

        if (exists) {
            throw new RuntimeException("Assessment result already exists");
        }

        AssessmentRounds round = assessmentRoundsRepository
                        .findById(request.getRoundId())
                        .orElseThrow(() -> new RuntimeException("Assessment round not found"));

        EvaluationCriteria criterion = evaluationCriteriaRepository
                        .findById(request.getCriterionId())
                        .orElseThrow(() -> new RuntimeException("Evaluation criterion not found"));

        Users evaluatedBy = usersRepository
                        .findById(request.getEvaluatedBy())
                        .orElseThrow(() -> new RuntimeException("Evaluator not found"));

        AssessmentResults result = new AssessmentResults();

        result.setInternshipAssignment(assignment);
        result.setAssessmentRound(round);
        result.setEvaluationCriteria(criterion);
        result.setScore(request.getScore());
        result.setComments(request.getComments());
        result.setEvaluatedBy(evaluatedBy);
        result.setEvaluationDate(LocalDateTime.now());
        result.setCreatedAt(LocalDateTime.now());
        result.setUpdatedAt(LocalDateTime.now());

        AssessmentResults savedResult = assessmentResultsRepository.save(result);

        return assessmentResaultMapper.toResponse(savedResult);

    }



    @Override
    public AssessmentResultResponse updateAssessmentResult(
            Integer resultId,
            AssessmentResultUpdateRequest request
    ) {

        AssessmentResults result = assessmentResultsRepository
                        .findByResultIdAndEvaluatedBy_UserId(
                                resultId,
                                request.getEvaluatedBy()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Assessment result not found or access denied"
                                ));

        result.setScore(request.getScore());
        result.setComments(request.getComments());
        result.setUpdatedAt(LocalDateTime.now());

        AssessmentResults updatedResult = assessmentResultsRepository.save(result);

        return assessmentResaultMapper.toResponse(updatedResult);


    }
}
