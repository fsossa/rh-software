package com.rhsoftware.backend.dto;

import com.rhsoftware.backend.model.TypeContrat;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ContratRequest {
  @NotNull private Long collaborateurId;
  @NotNull private TypeContrat typeContrat;
  @NotNull @DecimalMin("0.0") private BigDecimal salaireMensuel;
  @NotNull private LocalDate dateDebut;
  private LocalDate dateFin;
  public Long getCollaborateurId(){return collaborateurId;} public void setCollaborateurId(Long collaborateurId){this.collaborateurId=collaborateurId;}
  public TypeContrat getTypeContrat(){return typeContrat;} public void setTypeContrat(TypeContrat typeContrat){this.typeContrat=typeContrat;}
  public BigDecimal getSalaireMensuel(){return salaireMensuel;} public void setSalaireMensuel(BigDecimal salaireMensuel){this.salaireMensuel=salaireMensuel;}
  public LocalDate getDateDebut(){return dateDebut;} public void setDateDebut(LocalDate dateDebut){this.dateDebut=dateDebut;}
  public LocalDate getDateFin(){return dateFin;} public void setDateFin(LocalDate dateFin){this.dateFin=dateFin;}
}