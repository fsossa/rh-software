package com.rhsoftware.backend.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class PaieRequest {
  @NotNull private Long collaborateurId;
  @NotBlank private String mois;
  @NotNull @DecimalMin("0.0") private BigDecimal salaireBase;
  @NotNull @DecimalMin("0.0") private BigDecimal primes;
  @NotNull @DecimalMin("0.0") private BigDecimal retenues;
  public Long getCollaborateurId(){return collaborateurId;} public void setCollaborateurId(Long collaborateurId){this.collaborateurId=collaborateurId;}
  public String getMois(){return mois;} public void setMois(String mois){this.mois=mois;}
  public BigDecimal getSalaireBase(){return salaireBase;} public void setSalaireBase(BigDecimal salaireBase){this.salaireBase=salaireBase;}
  public BigDecimal getPrimes(){return primes;} public void setPrimes(BigDecimal primes){this.primes=primes;}
  public BigDecimal getRetenues(){return retenues;} public void setRetenues(BigDecimal retenues){this.retenues=retenues;}
}