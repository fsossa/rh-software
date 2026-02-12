package com.rhsoftware.backend.service;

import com.rhsoftware.backend.dto.DashboardResponse;
import com.rhsoftware.backend.model.AbsenceStatus;
import com.rhsoftware.backend.repository.AbsenceRepository;
import com.rhsoftware.backend.repository.CollaborateurRepository;
import com.rhsoftware.backend.repository.PaieRepository;
import com.rhsoftware.backend.repository.PlanningItemRepository;
import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
  private final CollaborateurRepository collaborateurRepository;
  private final AbsenceRepository absenceRepository;
  private final PlanningItemRepository planningRepository;
  private final PaieRepository paieRepository;

  public DashboardService(CollaborateurRepository collaborateurRepository,AbsenceRepository absenceRepository,PlanningItemRepository planningRepository,PaieRepository paieRepository){
    this.collaborateurRepository=collaborateurRepository; this.absenceRepository=absenceRepository; this.planningRepository=planningRepository; this.paieRepository=paieRepository;
  }

  public DashboardResponse get(){
    LocalDate now=LocalDate.now();
    LocalDate start=now.with(DayOfWeek.MONDAY); LocalDate end=now.with(DayOfWeek.SUNDAY);
    BigDecimal masse=paieRepository.findAll().stream().map(p -> p.getNetAPayer()==null ? BigDecimal.ZERO : p.getNetAPayer()).reduce(BigDecimal.ZERO,BigDecimal::add);
    return new DashboardResponse(collaborateurRepository.count(),collaborateurRepository.countByActif(true),absenceRepository.countByStatus(AbsenceStatus.EN_ATTENTE),planningRepository.countByDateInterventionBetween(start,end),masse);
  }
}