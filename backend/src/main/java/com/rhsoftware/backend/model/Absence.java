package com.rhsoftware.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "absences")
public class Absence {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "collaborateur_id", nullable = false)
  private Collaborateur collaborateur;
  @Enumerated(EnumType.STRING) @Column(nullable = false)
  private AbsenceType type;
  @Enumerated(EnumType.STRING) @Column(nullable = false)
  private AbsenceStatus status;
  @Column(nullable = false) private LocalDate dateDebut;
  @Column(nullable = false) private LocalDate dateFin;
  @Column(length = 500) private String commentaire;

  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public Collaborateur getCollaborateur(){return collaborateur;} public void setCollaborateur(Collaborateur collaborateur){this.collaborateur=collaborateur;}
  public AbsenceType getType(){return type;} public void setType(AbsenceType type){this.type=type;}
  public AbsenceStatus getStatus(){return status;} public void setStatus(AbsenceStatus status){this.status=status;}
  public LocalDate getDateDebut(){return dateDebut;} public void setDateDebut(LocalDate dateDebut){this.dateDebut=dateDebut;}
  public LocalDate getDateFin(){return dateFin;} public void setDateFin(LocalDate dateFin){this.dateFin=dateFin;}
  public String getCommentaire(){return commentaire;} public void setCommentaire(String commentaire){this.commentaire=commentaire;}
}