package tn.aymen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.aymen.model.User;


import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByusername(String username);
    boolean existsByusername(String username);
}
