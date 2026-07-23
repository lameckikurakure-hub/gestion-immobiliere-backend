package com.example.gestionimmobilier.dtos;

import java.time.LocalDate;

import com.example.gestionimmobilier.entities.ModePaiement;

public class PaiementResponseDTO {
    
    private Long id;
    private Double montant;
    private LocalDate datePaiement;
    private ModePaiement modePaiement;
    private String commentaire;
    
    // Référence vente
    private Long venteId;
    private String venteBienReference;
    
    // Référence location
    private Long locationId;
    private String locationBienReference;
    private String locataireNom;
    
    private String typePaiement; // "VENTE" ou "LOCATION"
    
    // Constructeurs
    public PaiementResponseDTO() {}
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public String getCommentaire() {
        return commentaire;
    }
    
    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
    
    public Long getVenteId() {
        return venteId;
    }
    
    public void setVenteId(Long venteId) {
        this.venteId = venteId;
    }
    
    public String getVenteBienReference() {
        return venteBienReference;
    }
    
    public void setVenteBienReference(String venteBienReference) {
        this.venteBienReference = venteBienReference;
    }
    
    public Long getLocationId() {
        return locationId;
    }
    
    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }
    
    public String getLocationBienReference() {
        return locationBienReference;
    }
    
    public void setLocationBienReference(String locationBienReference) {
        this.locationBienReference = locationBienReference;
    }
    
    public String getLocataireNom() {
        return locataireNom;
    }
    
    public void setLocataireNom(String locataireNom) {
        this.locataireNom = locataireNom;
    }
    
    public String getTypePaiement() {
        return typePaiement;
    }
    
    public void setTypePaiement(String typePaiement) {
        this.typePaiement = typePaiement;
    }
}