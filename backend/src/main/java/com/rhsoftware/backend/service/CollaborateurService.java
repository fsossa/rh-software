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

  public CollaborateurService(CollaborateurRepository repository) {
    this.repository = repository;
  }

  public List<Collaborateur> list(Boolean actif) {
    if (actif == null) {
      return repository.findAll();
    }
    return repository.findByActif(actif);
  }

  public Collaborateur create(CollaborateurRequest request) {
    Collaborateur collaborateur = new Collaborateur();
    mapRequest(collaborateur, request);
    return repository.save(collaborateur);
  }

  public Collaborateur update(Long id, CollaborateurRequest request) {
    Collaborateur existing = repository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Collaborateur introuvable: " + id));
    mapRequest(existing, request);
    return repository.save(existing);
  }

  public void delete(Long id) {
    if (!repository.existsById(id)) {
      throw new EntityNotFoundException("Collaborateur introuvable: " + id);
    }
    repository.deleteById(id);
  }

  private void mapRequest(Collaborateur target, CollaborateurRequest request) {
    target.setNom(request.getNom());
    target.setPrenom(request.getPrenom());
    target.setEmail(request.getEmail());
    target.setTelephone(request.getTelephone());
    target.setService(request.getService());
    target.setTypeContrat(request.getTypeContrat());
    target.setDateEmbauche(request.getDateEmbauche());
    target.setActif(request.getActif());
  }
}
