package com.example.gestionimmobilier.dtos;

import com.example.gestionimmobilier.entities.ModePaiement;
import java.time.LocalDate;

public class PaiementSummaryDTO {
    
    private Long paiementId;
    private Double montant;
    private LocalDate datePaiement;
    private ModePaiement modePaiement;
    private String typePaiement; // "VENTE" ou "LOCATION"
    private String reference;
    private String commentaire;
    
    // ===== GETTERS & SETTERS =====
    
    public Long getPaiementId() { return paiementId; }
    public void setPaiementId(Long paiementId) { this.paiementId = paiementId; }
    
    public Double getMontant() { return montant; }
    public void setMontant(Double montant) { this.montant = montant; }
    
    public LocalDate getDatePaiement() { return datePaiement; }
    public void setDatePaiement(LocalDate datePaiement) { this.datePaiement = datePaiement; }
    
    public ModePaiement getModePaiement() { return modePaiement; }
    public void setModePaiement(ModePaiement modePaiement) { this.modePaiement = modePaiement; }
    
    public String getTypePaiement() { return typePaiement; }
    public void setTypePaiement(String typePaiement) { this.typePaiement = typePaiement; }
    
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}