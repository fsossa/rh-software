package com.rhsoftware.backend.web;

import com.rhsoftware.backend.dto.ContratRequest;
import com.rhsoftware.backend.model.Contrat;
import com.rhsoftware.backend.service.ContratService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contrats")
public class ContratController {
  private final ContratService service;
  public ContratController(ContratService service){this.service=service;}
  @GetMapping public List<Contrat> list(){return service.list();}
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Contrat create(@Valid @RequestBody ContratRequest request){return service.create(request);}  
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}  
}