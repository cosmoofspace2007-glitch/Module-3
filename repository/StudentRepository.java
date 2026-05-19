package m3.module3.repository;

import m3.module3.entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Students, Integer>
{
    List<Students> findByMentor_User_UserId(int mentorId);
}
