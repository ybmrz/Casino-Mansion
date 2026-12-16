package de.htwberlin.casino.banking.repository.user;

import de.htwberlin.casino.banking.model.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
