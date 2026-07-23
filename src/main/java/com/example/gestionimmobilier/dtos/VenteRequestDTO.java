package com.example.gestionimmobilier.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

import com.example.gestionimmobilier.entities.StatutVente;

public class VenteRequestDTO {
    
    @NotNull(message = "L'ID du bien est obligatoire")
    private Long bienId;
    
    @NotNull(message = "L'ID de l'acquéreur est obligatoire")
    private Long acquereurId;
    
    @NotNull(message = "Le prix final est obligatoire")
    @Positive(message = "Le prix doit être positif")
    private Double prixFinal;
    
    private Double commission;
    
    private StatutVente statut;
    
    private LocalDate dateCompromis;
    
    private LocalDate dateActe;
    
    // Constructeurs
    public VenteRequestDTO() {}
    
    // Getters et Setters
    public Long getBienId() {
        return bienId;
    }
    
    public void setBienId(Long bienId) {
        this.bienId = bienId;
    }
    
    public Long getAcquereurId() {
        return acquereurId;
    }
    
    public void setAcquereurId(Long acquereurId) {
        this.acquereurId = acquereurId;
    }
    
    public Double getPrixFinal() {
        return prixFinal;
    }
    
    public void setPrixFinal(Double prixFinal) {
        this.prixFinal = prixFinal;
    }
    
    public Double getCommission() {
        return commission;
    }
    
    public void setCommission(Double commission) {
        this.commission = commission;
    }
    
    public StatutVente getStatut() {
        return statut;
    }
    
    public void setStatut(StatutVente statut) {
        this.statut = statut;
    }
    
    public LocalDate getDateCompromis() {
        return dateCompromis;
    }
    
    public void setDateCompromis(LocalDate dateCompromis) {
        this.dateCompromis = dateCompromis;
    }
    
    public LocalDate getDateActe() {
        return dateActe;
    }
    
    public void setDateActe(LocalDate dateActe) {
        this.dateActe = dateActe;
    }
}