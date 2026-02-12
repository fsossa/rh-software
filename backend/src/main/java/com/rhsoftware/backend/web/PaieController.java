package com.rhsoftware.backend.web;

import com.rhsoftware.backend.dto.PaieRequest;
import com.rhsoftware.backend.model.Paie;
import com.rhsoftware.backend.service.PaieService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/paies")
public class PaieController {
  private final PaieService service;
  public PaieController(PaieService service){this.service=service;}
  @GetMapping public List<Paie> list(){return service.list();}
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Paie create(@Valid @RequestBody PaieRequest request){return service.create(request);}  
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}  
}