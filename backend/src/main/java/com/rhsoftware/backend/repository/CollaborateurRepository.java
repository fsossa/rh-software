package com.rhsoftware.backend.repository;

import com.rhsoftware.backend.model.Collaborateur;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollaborateurRepository extends JpaRepository<Collaborateur, Long> {
  List<Collaborateur> findByActif(boolean actif);
  long countByActif(boolean actif);
}