package com.rhsoftware.backend.dto;

import java.math.BigDecimal;

public class DashboardResponse {
  private long totalCollaborateurs;
  private long collaborateursActifs;
  private long absencesEnAttente;
  private long interventionsSemaine;
  private BigDecimal masseSalariale;
  public DashboardResponse(long totalCollaborateurs,long collaborateursActifs,long absencesEnAttente,long interventionsSemaine,BigDecimal masseSalariale){
    this.totalCollaborateurs=totalCollaborateurs;this.collaborateursActifs=collaborateursActifs;this.absencesEnAttente=absencesEnAttente;this.interventionsSemaine=interventionsSemaine;this.masseSalariale=masseSalariale;
  }
  public long getTotalCollaborateurs(){return totalCollaborateurs;}
  public long getCollaborateursActifs(){return collaborateursActifs;}
  public long getAbsencesEnAttente(){return absencesEnAttente;}
  public long getInterventionsSemaine(){return interventionsSemaine;}
  public BigDecimal getMasseSalariale(){return masseSalariale;}
}