package com.rhsoftware.backend.repository;

import com.rhsoftware.backend.model.PlanningItem;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanningItemRepository extends JpaRepository<PlanningItem, Long> {
  long countByDateInterventionBetween(LocalDate start, LocalDate end);
}