package com.rhsoftware.backend.repository;

import com.rhsoftware.backend.model.Absence;
import com.rhsoftware.backend.model.AbsenceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AbsenceRepository extends JpaRepository<Absence, Long> {
  long countByStatus(AbsenceStatus status);
}