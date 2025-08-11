package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users, String> {
    Optional<Users> findByUsername(String username);
    Optional<Users> findByEmail(String email);
    Optional<Users> findByMobile(String mobile);

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
