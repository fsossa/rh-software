package com.rhsoftware.backend.service;

import com.rhsoftware.backend.dto.AbsenceRequest;
import com.rhsoftware.backend.model.Absence;
import com.rhsoftware.backend.model.Collaborateur;
import com.rhsoftware.backend.repository.AbsenceRepository;
import com.rhsoftware.backend.repository.CollaborateurRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AbsenceService {
  private final AbsenceRepository repository; private final CollaborateurRepository collaborateurRepository;
  public AbsenceService(AbsenceRepository repository, CollaborateurRepository collaborateurRepository){this.repository=repository;this.collaborateurRepository=collaborateurRepository;}
  public List<Absence> list(){return repository.findAll();}
  public Absence create(AbsenceRequest r){
    if(r.getDateFin().isBefore(r.getDateDebut())) throw new IllegalArgumentException("dateFin doit etre apres dateDebut");
    Collaborateur c=collaborateurRepository.findById(r.getCollaborateurId()).orElseThrow(() -> new EntityNotFoundException("Collaborateur introuvable: "+r.getCollaborateurId()));
    Absence a=new Absence(); a.setCollaborateur(c); a.setType(r.getType()); a.setStatus(r.getStatus()); a.setDateDebut(r.getDateDebut()); a.setDateFin(r.getDateFin()); a.setCommentaire(r.getCommentaire());
    return repository.save(a);
  }
  public void delete(Long id){ if(!repository.existsById(id)){throw new EntityNotFoundException("Absence introuvable: "+id);} repository.deleteById(id); }
}