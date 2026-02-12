package com.rhsoftware.backend.dto;

import com.rhsoftware.backend.model.TypeContrat;
import com.rhsoftware.backend.model.TypeService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class CollaborateurRequest {

  @NotBlank
  private String nom;

  @NotBlank
  private String prenom;

  @NotBlank
  @Email
  private String email;

  @NotBlank
  private String telephone;

  @NotNull
  private TypeService service;

  @NotNull
  private TypeContrat typeContrat;

  @NotNull
  private LocalDate dateEmbauche;

  @NotNull
  private Boolean actif;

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

  public Boolean getActif() {
    return actif;
  }

  public void setActif(Boolean actif) {
    this.actif = actif;
  }
}
