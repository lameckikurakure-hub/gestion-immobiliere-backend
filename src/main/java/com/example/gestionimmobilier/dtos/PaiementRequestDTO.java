package com.example.gestionimmobilier.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

import com.example.gestionimmobilier.entities.ModePaiement;

public class PaiementRequestDTO {
    
    @NotNull(message = "Le montant est obligatoire")
    @Positive(message = "Le montant doit être positif")
    private Double montant;
    
    @NotNull(message = "La date de paiement est obligatoire")
    private LocalDate datePaiement;
    
    @NotNull(message = "Le mode de paiement est obligatoire")
    private ModePaiement modePaiement;
    
    private Long referenceVenteId;
    
    private Long referenceLocationId;
    
    private String commentaire;
    
    // Constructeurs
    public PaiementRequestDTO() {}
    
    // Getters et Setters
    public Double getMontant() {
        return montant;
    }
    
    public void setMontant(Double montant) {
        this.montant = montant;
    }
    
    public LocalDate getDatePaiement() {
        return datePaiement;
    }
    
    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }
    
    public ModePaiement getModePaiement() {
        return modePaiement;
    }
    
    public void setModePaiement(ModePaiement modePaiement) {
        this.modePaiement = modePaiement;
    }
    
    public Long getReferenceVenteId() {
        return referenceVenteId;
    }
    
    public void setReferenceVenteId(Long referenceVenteId) {
        this.referenceVenteId = referenceVenteId;
    }
    
    public Long getReferenceLocationId() {
        return referenceLocationId;
    }
    
    public void setReferenceLocationId(Long referenceLocationId) {
        this.referenceLocationId = referenceLocationId;
    }
    
    public String getCommentaire() {
        return commentaire;
    }
    
    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}