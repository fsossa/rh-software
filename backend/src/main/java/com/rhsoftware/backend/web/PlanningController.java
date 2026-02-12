package com.rhsoftware.backend.web;

import com.rhsoftware.backend.dto.PlanningRequest;
import com.rhsoftware.backend.model.PlanningItem;
import com.rhsoftware.backend.service.PlanningService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/plannings")
public class PlanningController {
  private final PlanningService service;
  public PlanningController(PlanningService service){this.service=service;}
  @GetMapping public List<PlanningItem> list(){return service.list();}
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public PlanningItem create(@Valid @RequestBody PlanningRequest request){return service.create(request);}  
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}  
}