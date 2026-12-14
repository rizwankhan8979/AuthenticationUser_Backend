package authentication.Repository;

import authentication.Entity.AuthUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<AuthUser, Long> {
    Optional<AuthUser> findByUsername(String username);
    Optional<AuthUser> findByPassword(String password);
    Optional<AuthUser> findByEmail(String email);
    Optional<AuthUser> findByPasswordAndUsername(String password, String username);
}
