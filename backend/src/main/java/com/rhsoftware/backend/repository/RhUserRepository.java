package com.rhsoftware.backend.repository;

import com.rhsoftware.backend.model.RhUser;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RhUserRepository extends JpaRepository<RhUser, Long> {
  Optional<RhUser> findByUsername(String username);
  boolean existsByUsername(String username);
}