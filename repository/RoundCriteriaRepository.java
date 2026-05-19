package m3.module3.repository;


import m3.module3.entity.RoundCriteria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoundCriteriaRepository extends JpaRepository<RoundCriteria, Integer> {

    List<RoundCriteria> findByAssessmentRound_RoundId(Integer roundId);
    boolean existsByAssessmentRound_RoundIdAndEvaluationCriteria_CriterionId(Integer roundId, Integer criterionId);
}
