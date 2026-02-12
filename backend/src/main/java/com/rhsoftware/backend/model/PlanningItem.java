package com.rhsoftware.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "planning_items")
public class PlanningItem {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "collaborateur_id", nullable = false)
  private Collaborateur collaborateur;
  @Column(nullable = false) private LocalDate dateIntervention;
  @Column(nullable = false) private LocalTime heureDebut;
  @Column(nullable = false) private LocalTime heureFin;
  @Column(nullable = false) private String mission;
  @Column(nullable = false) private String lieu;

  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public Collaborateur getCollaborateur(){return collaborateur;} public void setCollaborateur(Collaborateur collaborateur){this.collaborateur=collaborateur;}
  public LocalDate getDateIntervention(){return dateIntervention;} public void setDateIntervention(LocalDate dateIntervention){this.dateIntervention=dateIntervention;}
  public LocalTime getHeureDebut(){return heureDebut;} public void setHeureDebut(LocalTime heureDebut){this.heureDebut=heureDebut;}
  public LocalTime getHeureFin(){return heureFin;} public void setHeureFin(LocalTime heureFin){this.heureFin=heureFin;}
  public String getMission(){return mission;} public void setMission(String mission){this.mission=mission;}
  public String getLieu(){return lieu;} public void setLieu(String lieu){this.lieu=lieu;}
}