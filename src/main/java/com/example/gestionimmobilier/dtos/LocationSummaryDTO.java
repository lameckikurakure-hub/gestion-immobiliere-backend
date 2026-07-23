package com.example.gestionimmobilier.dtos;

import com.example.gestionimmobilier.entities.StatutLocation;
import java.time.LocalDate;

public class LocationSummaryDTO {
    
    private Long locationId;
    private String bienReference;
    private String bienAdresse;
    private Double loyerMensuel;
    private Double chargesMensuelles;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutLocation statut;
    private Double totalPaye;
    private Double totalImpaye;
    
    // ===== GETTERS & SETTERS =====
    
    public Long getLocationId() { return locationId; }
    public void setLocationId(Long locationId) { this.locationId = locationId; }
    
    public String getBienReference() { return bienReference; }
    public void setBienReference(String bienReference) { this.bienReference = bienReference; }
    
    public String getBienAdresse() { return bienAdresse; }
    public void setBienAdresse(String bienAdresse) { this.bienAdresse = bienAdresse; }
    
    public Double getLoyerMensuel() { return loyerMensuel; }
    public void setLoyerMensuel(Double loyerMensuel) { this.loyerMensuel = loyerMensuel; }
    
    public Double getChargesMensuelles() { return chargesMensuelles; }
    public void setChargesMensuelles(Double chargesMensuelles) { this.chargesMensuelles = chargesMensuelles; }
    
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    
    public StatutLocation getStatut() { return statut; }
    public void setStatut(StatutLocation statut) { this.statut = statut; }
    
    public Double getTotalPaye() { return totalPaye; }
    public void setTotalPaye(Double totalPaye) { this.totalPaye = totalPaye; }
    
    public Double getTotalImpaye() { return totalImpaye; }
    public void setTotalImpaye(Double totalImpaye) { this.totalImpaye = totalImpaye; }
}