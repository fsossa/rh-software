package com.rhsoftware.backend.service;

import com.rhsoftware.backend.dto.PlanningRequest;
import com.rhsoftware.backend.model.Collaborateur;
import com.rhsoftware.backend.model.PlanningItem;
import com.rhsoftware.backend.repository.CollaborateurRepository;
import com.rhsoftware.backend.repository.PlanningItemRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PlanningService {
  private final PlanningItemRepository repository; private final CollaborateurRepository collaborateurRepository;
  public PlanningService(PlanningItemRepository repository, CollaborateurRepository collaborateurRepository){this.repository=repository;this.collaborateurRepository=collaborateurRepository;}
  public List<PlanningItem> list(){return repository.findAll();}
  public PlanningItem create(PlanningRequest r){
    if(!r.getHeureFin().isAfter(r.getHeureDebut())) throw new IllegalArgumentException("heureFin doit etre apres heureDebut");
    Collaborateur c=collaborateurRepository.findById(r.getCollaborateurId()).orElseThrow(() -> new EntityNotFoundException("Collaborateur introuvable: "+r.getCollaborateurId()));
    PlanningItem p=new PlanningItem(); p.setCollaborateur(c); p.setDateIntervention(r.getDateIntervention()); p.setHeureDebut(r.getHeureDebut()); p.setHeureFin(r.getHeureFin()); p.setMission(r.getMission()); p.setLieu(r.getLieu());
    return repository.save(p);
  }
  public void delete(Long id){ if(!repository.existsById(id)){throw new EntityNotFoundException("Planning introuvable: "+id);} repository.deleteById(id); }
}