package m3.module3.repository;

import m3.module3.entity.Enum.Role;
import m3.module3.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Integer> {

    Optional<Users> findByEmail(String email);
    List<Users> findByRole(Role role);
    boolean existsByEmail(String email);
    Optional<Users> findByUsername(String username);

};
