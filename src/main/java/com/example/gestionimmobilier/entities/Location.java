package com.example.gestionimmobilier.entities;   

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "locations")
public class Location {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "bien_id", nullable = false, unique = true)
    private Bien bien;
    
    @ManyToOne
    @JoinColumn(name = "locataire_id", nullable = false)
    private Client locataire;
    
    @ManyToOne
    @JoinColumn(name = "bailleur_id", nullable = false)
    private Client bailleur;
    
    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;
    
    @Column(name = "date_fin")
    private LocalDate dateFin;
    
    @Column(name = "duree_mois", nullable = false)
    private Integer dureeMois;
    
    @Column(name = "loyer_mensuel", nullable = false)
    private Double loyerMensuel;
    
    @Column(name = "charges_mensuelles")
    private Double chargesMensuelles = 0.0;
    
    @Column(name = "depot_garantie", nullable = false)
    private Double depotGarantie;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutLocation statut = StatutLocation.ACTIF;
    
    @Column(name = "date_creation")
    private LocalDateTime dateCreation = LocalDateTime.now();
    
    // =============================================
    // CONSTRUCTEURS
    // =============================================
    
    public Location() {}
    
    public Location(Long id, Bien bien, Client locataire, Client bailleur, LocalDate dateDebut,
                    LocalDate dateFin, Integer dureeMois, Double loyerMensuel, Double chargesMensuelles,
                    Double depotGarantie, StatutLocation statut, LocalDateTime dateCreation) {
        this.id = id;
        this.bien = bien;
        this.locataire = locataire;
        this.bailleur = bailleur;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.dureeMois = dureeMois;
        this.loyerMensuel = loyerMensuel;
        this.chargesMensuelles = chargesMensuelles;
        this.depotGarantie = depotGarantie;
        this.statut = statut;
        this.dateCreation = dateCreation;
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
    
    public Bien getBien() {
        return bien;
    }
    
    public void setBien(Bien bien) {
        this.bien = bien;
    }
    
    public Client getLocataire() {
        return locataire;
    }
    
    public void setLocataire(Client locataire) {
        this.locataire = locataire;
    }
    
    public Client getBailleur() {
        return bailleur;
    }
    
    public void setBailleur(Client bailleur) {
        this.bailleur = bailleur;
    }
    
    public LocalDate getDateDebut() {
        return dateDebut;
    }
    
    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }
    
    public LocalDate getDateFin() {
        return dateFin;
    }
    
    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }
    
    public Integer getDureeMois() {
        return dureeMois;
    }
    
    public void setDureeMois(Integer dureeMois) {
        this.dureeMois = dureeMois;
    }
    
    public Double getLoyerMensuel() {
        return loyerMensuel;
    }
    
    public void setLoyerMensuel(Double loyerMensuel) {
        this.loyerMensuel = loyerMensuel;
    }
    
    public Double getChargesMensuelles() {
        return chargesMensuelles;
    }
    
    public void setChargesMensuelles(Double chargesMensuelles) {
        this.chargesMensuelles = chargesMensuelles;
    }
    
    public Double getDepotGarantie() {
        return depotGarantie;
    }
    
    public void setDepotGarantie(Double depotGarantie) {
        this.depotGarantie = depotGarantie;
    }
    
    public StatutLocation getStatut() {
        return statut;
    }
    
    public void setStatut(StatutLocation statut) {
        this.statut = statut;
    }
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    // =============================================
    // toString
    // =============================================
    
    @Override
    public String toString() {
        return "Location{" +
                "id=" + id +
                ", bien=" + bien.getReference() +
                ", locataire=" + locataire.getNom() +
                ", loyerMensuel=" + loyerMensuel +
                ", statut=" + statut +
                '}';
    }
}