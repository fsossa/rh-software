package com.rhsoftware.backend.repository;

import com.rhsoftware.backend.model.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContratRepository extends JpaRepository<Contrat, Long> {
}