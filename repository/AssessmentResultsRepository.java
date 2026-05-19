package m3.module3.repository;

import m3.module3.entity.AssessmentResults;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssessmentResultsRepository extends JpaRepository<AssessmentResults, Integer>
{
List<AssessmentResults> findByInternshipAssignment_Mentor_MentorId(Integer mentorId);
List<AssessmentResults> findByInternshipAssignment_Student_StudentId(Integer studentId);
List<AssessmentResults> findByInternshipAssignment_AssignmentId(Integer assignmentId);
List<AssessmentResults> findByInternshipAssignment_Mentor_MentorIdAndInternshipAssignment_AssignmentId(Integer mentorId, Integer assignmentId);
List<AssessmentResults> findByInternshipAssignment_Student_StudentIdAndInternshipAssignment_AssignmentId(Integer studentId, Integer assignmentId);
boolean existsByInternshipAssignment_AssignmentIdAndAssessmentRound_RoundIdAndEvaluationCriteria_CriterionId(Integer assignmentId, Integer roundId, Integer criterionId);
Optional<AssessmentResults> findByResultIdAndEvaluatedBy_UserId(Integer resultId,Integer userId);
}

