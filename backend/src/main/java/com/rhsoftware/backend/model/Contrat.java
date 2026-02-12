package com.rhsoftware.backend.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "contrats")
public class Contrat {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "collaborateur_id", nullable = false)
  private Collaborateur collaborateur;
  @Enumerated(EnumType.STRING) @Column(nullable = false)
  private TypeContrat typeContrat;
  @Column(nullable = false, precision = 12, scale = 2)
  private BigDecimal salaireMensuel;
  @Column(nullable = false)
  private LocalDate dateDebut;
  private LocalDate dateFin;

  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public Collaborateur getCollaborateur(){return collaborateur;} public void setCollaborateur(Collaborateur collaborateur){this.collaborateur=collaborateur;}
  public TypeContrat getTypeContrat(){return typeContrat;} public void setTypeContrat(TypeContrat typeContrat){this.typeContrat=typeContrat;}
  public BigDecimal getSalaireMensuel(){return salaireMensuel;} public void setSalaireMensuel(BigDecimal salaireMensuel){this.salaireMensuel=salaireMensuel;}
  public LocalDate getDateDebut(){return dateDebut;} public void setDateDebut(LocalDate dateDebut){this.dateDebut=dateDebut;}
  public LocalDate getDateFin(){return dateFin;} public void setDateFin(LocalDate dateFin){this.dateFin=dateFin;}
}