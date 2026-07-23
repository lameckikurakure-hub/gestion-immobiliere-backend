package com.example.gestionimmobilier.dtos;

import com.example.gestionimmobilier.entities.StatutVente;
import java.time.LocalDateTime;

public class VenteSummaryDTO {
    
    private Long venteId;
    private String bienReference;
    private String bienAdresse;
    private Double prixFinal;
    private StatutVente statut;
    private LocalDateTime dateOffre;
    private Double acompteVerse;
    
    // ===== GETTERS & SETTERS =====
    
    public Long getVenteId() { return venteId; }
    public void setVenteId(Long venteId) { this.venteId = venteId; }
    
    public String getBienReference() { return bienReference; }
    public void setBienReference(String bienReference) { this.bienReference = bienReference; }
    
    public String getBienAdresse() { return bienAdresse; }
    public void setBienAdresse(String bienAdresse) { this.bienAdresse = bienAdresse; }
    
    public Double getPrixFinal() { return prixFinal; }
    public void setPrixFinal(Double prixFinal) { this.prixFinal = prixFinal; }
    
    public StatutVente getStatut() { return statut; }
    public void setStatut(StatutVente statut) { this.statut = statut; }
    
    public LocalDateTime getDateOffre() { return dateOffre; }
    public void setDateOffre(LocalDateTime dateOffre) { this.dateOffre = dateOffre; }
    
    public Double getAcompteVerse() { return acompteVerse; }
    public void setAcompteVerse(Double acompteVerse) { this.acompteVerse = acompteVerse; }
}