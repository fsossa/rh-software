package com.rhsoftware.backend.service;

import com.rhsoftware.backend.dto.ContratRequest;
import com.rhsoftware.backend.model.Collaborateur;
import com.rhsoftware.backend.model.Contrat;
import com.rhsoftware.backend.repository.CollaborateurRepository;
import com.rhsoftware.backend.repository.ContratRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ContratService {
  private final ContratRepository repository; private final CollaborateurRepository collaborateurRepository;
  public ContratService(ContratRepository repository, CollaborateurRepository collaborateurRepository){this.repository=repository;this.collaborateurRepository=collaborateurRepository;}
  public List<Contrat> list(){return repository.findAll();}
  public Contrat create(ContratRequest r){
    Collaborateur c=collaborateurRepository.findById(r.getCollaborateurId()).orElseThrow(() -> new EntityNotFoundException("Collaborateur introuvable: "+r.getCollaborateurId()));
    Contrat contrat=new Contrat(); contrat.setCollaborateur(c); contrat.setTypeContrat(r.getTypeContrat()); contrat.setSalaireMensuel(r.getSalaireMensuel()); contrat.setDateDebut(r.getDateDebut()); contrat.setDateFin(r.getDateFin());
    return repository.save(contrat);
  }
  public void delete(Long id){ if(!repository.existsById(id)){throw new EntityNotFoundException("Contrat introuvable: "+id);} repository.deleteById(id); }
}