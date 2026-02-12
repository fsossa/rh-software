package com.rhsoftware.backend.service;

import com.rhsoftware.backend.dto.CollaborateurRequest;
import com.rhsoftware.backend.model.Collaborateur;
import com.rhsoftware.backend.repository.CollaborateurRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CollaborateurService {
  private final CollaborateurRepository repository;
  public CollaborateurService(CollaborateurRepository repository){this.repository=repository;}
  public List<Collaborateur> list(Boolean actif){ return actif==null ? repository.findAll() : repository.findByActif(actif); }
  public Collaborateur create(CollaborateurRequest r){ Collaborateur c=new Collaborateur(); map(c,r); return repository.save(c); }
  public Collaborateur update(Long id, CollaborateurRequest r){
    Collaborateur c=repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Collaborateur introuvable: "+id));
    map(c,r); return repository.save(c);
  }
  public void delete(Long id){ if(!repository.existsById(id)){throw new EntityNotFoundException("Collaborateur introuvable: "+id);} repository.deleteById(id); }
  private void map(Collaborateur c, CollaborateurRequest r){
    c.setNom(r.getNom()); c.setPrenom(r.getPrenom()); c.setEmail(r.getEmail()); c.setTelephone(r.getTelephone());
    c.setService(r.getService()); c.setTypeContrat(r.getTypeContrat()); c.setDateEmbauche(r.getDateEmbauche()); c.setActif(r.getActif());
  }
}