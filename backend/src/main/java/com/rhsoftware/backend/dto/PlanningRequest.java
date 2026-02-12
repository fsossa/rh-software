package com.rhsoftware.backend.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class PlanningRequest {
  @NotNull private Long collaborateurId;
  @NotNull private LocalDate dateIntervention;
  @NotNull private LocalTime heureDebut;
  @NotNull private LocalTime heureFin;
  @NotBlank private String mission;
  @NotBlank private String lieu;
  public Long getCollaborateurId(){return collaborateurId;} public void setCollaborateurId(Long collaborateurId){this.collaborateurId=collaborateurId;}
  public LocalDate getDateIntervention(){return dateIntervention;} public void setDateIntervention(LocalDate dateIntervention){this.dateIntervention=dateIntervention;}
  public LocalTime getHeureDebut(){return heureDebut;} public void setHeureDebut(LocalTime heureDebut){this.heureDebut=heureDebut;}
  public LocalTime getHeureFin(){return heureFin;} public void setHeureFin(LocalTime heureFin){this.heureFin=heureFin;}
  public String getMission(){return mission;} public void setMission(String mission){this.mission=mission;}
  public String getLieu(){return lieu;} public void setLieu(String lieu){this.lieu=lieu;}
}