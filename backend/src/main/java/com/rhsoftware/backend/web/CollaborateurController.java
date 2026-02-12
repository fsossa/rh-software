package com.rhsoftware.backend.web;

import com.rhsoftware.backend.dto.CollaborateurRequest;
import com.rhsoftware.backend.model.Collaborateur;
import com.rhsoftware.backend.service.CollaborateurService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/collaborateurs")
@CrossOrigin(origins = "http://localhost:4200")
public class CollaborateurController {

  private final CollaborateurService service;

  public CollaborateurController(CollaborateurService service) {
    this.service = service;
  }

  @GetMapping
  public List<Collaborateur> list(@RequestParam(required = false) Boolean actif) {
    return service.list(actif);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Collaborateur create(@Valid @RequestBody CollaborateurRequest request) {
    return service.create(request);
  }

  @PutMapping("/{id}")
  public Collaborateur update(@PathVariable Long id, @Valid @RequestBody CollaborateurRequest request) {
    return service.update(id, request);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    service.delete(id);
  }
}
