package com.rhsoftware.backend.web;

import com.rhsoftware.backend.dto.DashboardResponse;
import com.rhsoftware.backend.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
  private final DashboardService service;
  public DashboardController(DashboardService service){this.service=service;}
  @GetMapping public DashboardResponse get(){return service.get();}
}