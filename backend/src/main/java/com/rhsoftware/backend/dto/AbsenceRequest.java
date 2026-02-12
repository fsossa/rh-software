package com.rhsoftware.backend.dto;

import com.rhsoftware.backend.model.AbsenceStatus;
import com.rhsoftware.backend.model.AbsenceType;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class AbsenceRequest {
  @NotNull private Long collaborateurId;
  @NotNull private AbsenceType type;
  @NotNull private AbsenceStatus status;
  @NotNull private LocalDate dateDebut;
  @NotNull private LocalDate dateFin;
  private String commentaire;
  public Long getCollaborateurId(){return collaborateurId;} public void setCollaborateurId(Long collaborateurId){this.collaborateurId=collaborateurId;}
  public AbsenceType getType(){return type;} public void setType(AbsenceType type){this.type=type;}
  public AbsenceStatus getStatus(){return status;} public void setStatus(AbsenceStatus status){this.status=status;}
  public LocalDate getDateDebut(){return dateDebut;} public void setDateDebut(LocalDate dateDebut){this.dateDebut=dateDebut;}
  public LocalDate getDateFin(){return dateFin;} public void setDateFin(LocalDate dateFin){this.dateFin=dateFin;}
  public String getCommentaire(){return commentaire;} public void setCommentaire(String commentaire){this.commentaire=commentaire;}
}