package com.rhsoftware.backend.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "paies")
public class Paie {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "collaborateur_id", nullable = false)
  private Collaborateur collaborateur;
  @Column(nullable = false) private String mois;
  @Column(nullable = false, precision = 12, scale = 2) private BigDecimal salaireBase;
  @Column(nullable = false, precision = 12, scale = 2) private BigDecimal primes;
  @Column(nullable = false, precision = 12, scale = 2) private BigDecimal retenues;
  @Column(nullable = false, precision = 12, scale = 2) private BigDecimal netAPayer;

  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public Collaborateur getCollaborateur(){return collaborateur;} public void setCollaborateur(Collaborateur collaborateur){this.collaborateur=collaborateur;}
  public String getMois(){return mois;} public void setMois(String mois){this.mois=mois;}
  public BigDecimal getSalaireBase(){return salaireBase;} public void setSalaireBase(BigDecimal salaireBase){this.salaireBase=salaireBase;}
  public BigDecimal getPrimes(){return primes;} public void setPrimes(BigDecimal primes){this.primes=primes;}
  public BigDecimal getRetenues(){return retenues;} public void setRetenues(BigDecimal retenues){this.retenues=retenues;}
  public BigDecimal getNetAPayer(){return netAPayer;} public void setNetAPayer(BigDecimal netAPayer){this.netAPayer=netAPayer;}
}