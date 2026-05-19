package m3.module3.repository;

import m3.module3.entity.Mentors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MentorRepository extends JpaRepository<Mentors, Integer>
{
}
