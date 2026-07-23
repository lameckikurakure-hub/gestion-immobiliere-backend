package com.example.gestionimmobilier.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "paiements")
public class Paiement {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Double montant;
    
    @Column(name = "date_paiement", nullable = false)
    private LocalDate datePaiement;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "mode_paiement", nullable = false)
    private ModePaiement modePaiement;
    
    // ✅ CORRECTION : Utiliser votre entité Location
    @ManyToOne
    @JoinColumn(name = "reference_vente_id")
    private Vente referenceVente;
    
    // ✅ CORRECTION : Utiliser votre entité Location
    @ManyToOne
    @JoinColumn(name = "reference_location_id")
    private Location referenceLocation;  // ← ICI : Location de votre projet !
    
    @Column(length = 255)
    private String commentaire;
    
    // =============================================
    // CONSTRUCTEURS
    // =============================================
    
    public Paiement() {}
    
    public Paiement(Long id, Double montant, LocalDate datePaiement, ModePaiement modePaiement,
                    Vente referenceVente, Location referenceLocation, String commentaire) {
        this.id = id;
        this.montant = montant;
        this.datePaiement = datePaiement;
        this.modePaiement = modePaiement;
        this.referenceVente = referenceVente;
        this.referenceLocation = referenceLocation;
        this.commentaire = commentaire;
    }
    
    // =============================================
    // GETTERS ET SETTERS
    // =============================================
    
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
    
    public Vente getReferenceVente() {
        return referenceVente;
    }
    
    public void setReferenceVente(Vente referenceVente) {
        this.referenceVente = referenceVente;
    }
    
    // ✅ CORRECTION : Setter avec Location de votre projet
    public Location getReferenceLocation() {
        return referenceLocation;
    }
    
    // ✅ CORRECTION : Setter avec Location de votre projet
    public void setReferenceLocation(Location referenceLocation) {
        this.referenceLocation = referenceLocation;
    }
    
    public String getCommentaire() {
        return commentaire;
    }
    
    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}