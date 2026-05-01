package yyb.jullkabar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import yyb.jullkabar.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByResetToken(String token);

    Optional<User> findByUsername(String username);
}
