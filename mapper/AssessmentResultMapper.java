package m3.module3.mapper;


import m3.module3.dto.response.AssessmentResultResponse;
import m3.module3.entity.AssessmentResults;
import org.springframework.stereotype.Component;

@Component
public class AssessmentResultMapper {

    public AssessmentResultResponse toResponse(AssessmentResults result) {

        return AssessmentResultResponse.builder()
                .resultId(result.getResultId())
                .assignmentId(result.getInternshipAssignment().getAssignmentId())
                .studentId(result.getInternshipAssignment().getStudent().getStudentId())
                .studentName(result.getInternshipAssignment().getStudent().getUser().getFullName())
                .mentorId(result.getInternshipAssignment().getMentor().getMentorId())
                .mentorName(result.getInternshipAssignment().getMentor().getUser().getFullName())
                .roundId(result.getAssessmentRound().getRoundId())
                .roundName(result.getAssessmentRound().getRoundName())
                .criterionId(result.getEvaluationCriteria().getCriterionId())
                .criterionName(result.getEvaluationCriteria().getCriterionName())
                .score(result.getScore())
                .comments(result.getComments())
                .evaluatedById(result.getEvaluatedBy().getUserId())
                .evaluatedByName(result.getEvaluatedBy().getFullName())
                .evaluationDate(result.getEvaluationDate())
                .createdAt(result.getCreatedAt())
                .updatedAt(result.getUpdatedAt())
                .build();
    }
}

