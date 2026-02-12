package com.rhsoftware.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "collaborateurs")
public class Collaborateur {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String nom;

  @Column(nullable = false)
  private String prenom;

  @Column(nullable = false, unique = true)
  private String email;

  @Column(nullable = false)
  private String telephone;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TypeService service;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TypeContrat typeContrat;

  @Column(nullable = false)
  private LocalDate dateEmbauche;

  @Column(nullable = false)
  private boolean actif;

  public Collaborateur() {
  }

  public Collaborateur(Long id, String nom, String prenom, String email, String telephone,
                       TypeService service, TypeContrat typeContrat, LocalDate dateEmbauche,
                       boolean actif) {
    this.id = id;
    this.nom = nom;
    this.prenom = prenom;
    this.email = email;
    this.telephone = telephone;
    this.service = service;
    this.typeContrat = typeContrat;
    this.dateEmbauche = dateEmbauche;
    this.actif = actif;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNom() {
    return nom;
  }

  public void setNom(String nom) {
    this.nom = nom;
  }

  public String getPrenom() {
    return prenom;
  }

  public void setPrenom(String prenom) {
    this.prenom = prenom;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getTelephone() {
    return telephone;
  }

  public void setTelephone(String telephone) {
    this.telephone = telephone;
  }

  public TypeService getService() {
    return service;
  }

  public void setService(TypeService service) {
    this.service = service;
  }

  public TypeContrat getTypeContrat() {
    return typeContrat;
  }

  public void setTypeContrat(TypeContrat typeContrat) {
    this.typeContrat = typeContrat;
  }

  public LocalDate getDateEmbauche() {
    return dateEmbauche;
  }

  public void setDateEmbauche(LocalDate dateEmbauche) {
    this.dateEmbauche = dateEmbauche;
  }

  public boolean isActif() {
    return actif;
  }

  public void setActif(boolean actif) {
    this.actif = actif;
  }
}
