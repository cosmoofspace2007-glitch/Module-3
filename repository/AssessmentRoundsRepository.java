package m3.module3.repository;

import m3.module3.entity.AssessmentRounds;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssessmentRoundsRepository extends JpaRepository<AssessmentRounds, Integer>
{

    List<AssessmentRounds> findByInternshipPhase_PhaseId(Integer phaseId);
}