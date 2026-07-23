package com.example.gestionimmobilier.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public class EcheancierRequestDTO {
    
    @NotNull(message = "L'ID de la location est obligatoire")
    private Long locationId;
    
    @NotNull(message = "Le mois/année est obligatoire")
    private LocalDate moisAnnee;
    
    @NotNull(message = "Le montant dû est obligatoire")
    @Positive(message = "Le montant doit être positif")
    private Double montantDu;
    
    private Boolean paye = false;
    
    private LocalDate datePaiement;
    
    // Constructeurs
    public EcheancierRequestDTO() {}
    
    // Getters et Setters
    public Long getLocationId() {
        return locationId;
    }
    
    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }
    
    public LocalDate getMoisAnnee() {
        return moisAnnee;
    }
    
    public void setMoisAnnee(LocalDate moisAnnee) {
        this.moisAnnee = moisAnnee;
    }
    
    public Double getMontantDu() {
        return montantDu;
    }
    
    public void setMontantDu(Double montantDu) {
        this.montantDu = montantDu;
    }
    
    public Boolean getPaye() {
        return paye;
    }
    
    public void setPaye(Boolean paye) {
        this.paye = paye;
    }
    
    public LocalDate getDatePaiement() {
        return datePaiement;
    }
    
    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }
}