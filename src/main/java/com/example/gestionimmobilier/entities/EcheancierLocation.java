package com.example.gestionimmobilier.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "echeanciers_location")
public class EcheancierLocation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // ✅ CORRECTION : Utiliser votre entité Location
    @ManyToOne
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;  // ← ICI : Location de votre projet !
    
    @Column(name = "mois_annee", nullable = false)
    private LocalDate moisAnnee;
    
    @Column(name = "montant_dû", nullable = false)
    private Double montantDu;
    
    @Column(nullable = false)
    private Boolean paye = false;
    
    @Column(name = "date_paiement")
    private LocalDate datePaiement;
    
    // =============================================
    // CONSTRUCTEURS
    // =============================================
    
    public EcheancierLocation() {}
    
    public EcheancierLocation(Long id, Location location, LocalDate moisAnnee, 
                              Double montantDu, Boolean paye, LocalDate datePaiement) {
        this.id = id;
        this.location = location;
        this.moisAnnee = moisAnnee;
        this.montantDu = montantDu;
        this.paye = paye;
        this.datePaiement = datePaiement;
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
    
    // ✅ CORRECTION : Getter avec Location de votre projet
    public Location getLocation() {
        return location;
    }
    
    // ✅ CORRECTION : Setter avec Location de votre projet
    public void setLocation(Location location) {
        this.location = location;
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