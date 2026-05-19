package m3.module3.repository;

import m3.module3.entity.InternshipPhases;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InternshipPhaseRepository extends JpaRepository<InternshipPhases, Integer>
{
    boolean existsByPhaseName(String phaseName);
    boolean existsByPhaseNameAndPhaseIdNot(String phaseName, Integer phaseId);
}
