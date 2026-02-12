package com.rhsoftware.backend.service;

import com.rhsoftware.backend.dto.PaieRequest;
import com.rhsoftware.backend.model.Collaborateur;
import com.rhsoftware.backend.model.Paie;
import com.rhsoftware.backend.repository.CollaborateurRepository;
import com.rhsoftware.backend.repository.PaieRepository;
import jakarta.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PaieService {
  private final PaieRepository repository; private final CollaborateurRepository collaborateurRepository;
  public PaieService(PaieRepository repository, CollaborateurRepository collaborateurRepository){this.repository=repository;this.collaborateurRepository=collaborateurRepository;}
  public List<Paie> list(){return repository.findAll();}
  public Paie create(PaieRequest r){
    Collaborateur c=collaborateurRepository.findById(r.getCollaborateurId()).orElseThrow(() -> new EntityNotFoundException("Collaborateur introuvable: "+r.getCollaborateurId()));
    Paie p=new Paie(); p.setCollaborateur(c); p.setMois(r.getMois()); p.setSalaireBase(r.getSalaireBase()); p.setPrimes(r.getPrimes()); p.setRetenues(r.getRetenues());
    BigDecimal net=r.getSalaireBase().add(r.getPrimes()).subtract(r.getRetenues()); p.setNetAPayer(net.max(BigDecimal.ZERO));
    return repository.save(p);
  }
  public void delete(Long id){ if(!repository.existsById(id)){throw new EntityNotFoundException("Paie introuvable: "+id);} repository.deleteById(id); }
}