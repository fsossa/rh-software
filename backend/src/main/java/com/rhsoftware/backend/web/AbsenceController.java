package com.rhsoftware.backend.web;

import com.rhsoftware.backend.dto.AbsenceRequest;
import com.rhsoftware.backend.model.Absence;
import com.rhsoftware.backend.service.AbsenceService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/absences")
public class AbsenceController {
  private final AbsenceService service;
  public AbsenceController(AbsenceService service){this.service=service;}
  @GetMapping public List<Absence> list(){return service.list();}
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Absence create(@Valid @RequestBody AbsenceRequest request){return service.create(request);}  
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}  
}