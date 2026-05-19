package m3.module3.repository;

import m3.module3.entity.AssessmentRoundCriteria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssessmentRoundsCriteriaRepository extends JpaRepository<AssessmentRoundCriteria, Integer>
{
    void deleteByAssessmentRound_RoundId(Integer roundId);
}
