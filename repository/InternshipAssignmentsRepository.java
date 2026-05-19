package m3.module3.repository;

import m3.module3.entity.InternshipAssignments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InternshipAssignmentsRepository
        extends JpaRepository<InternshipAssignments, Integer> {

    List<InternshipAssignments> findByMentor_MentorId(Integer mentorId);
    List<InternshipAssignments> findByStudent_StudentId(Integer studentId);
    Optional<InternshipAssignments> findByAssignmentIdAndMentor_MentorId(Integer assignmentId, Integer mentorId);
    Optional<InternshipAssignments> findByAssignmentIdAndStudent_StudentId(Integer assignmentId, Integer studentId);
    boolean existsByStudent_StudentIdAndInternshipPhase_PhaseId(Integer studentId, Integer phaseId);
}
