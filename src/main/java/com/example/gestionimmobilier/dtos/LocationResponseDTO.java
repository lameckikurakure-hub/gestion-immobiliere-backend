package com.example.gestionimmobilier.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.gestionimmobilier.entities.StatutLocation;

public class LocationResponseDTO {
    
    private Long id;
    private Long bienId;
    private String bienReference;
    private String bienAdresse;
    private Long locataireId;
    private String locataireNom;
    private String locatairePrenom;
    private Long bailleurId;
    private String bailleurNom;
    private String bailleurPrenom;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Integer dureeMois;
    private Double loyerMensuel;
    private Double chargesMensuelles;
    private Double depotGarantie;
    private StatutLocation statut;
    private LocalDateTime dateCreation;
    
    // Constructeurs
    public LocationResponseDTO() {}
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getBienId() {
        return bienId;
    }
    
    public void setBienId(Long bienId) {
        this.bienId = bienId;
    }
    
    public String getBienReference() {
        return bienReference;
    }
    
    public void setBienReference(String bienReference) {
        this.bienReference = bienReference;
    }
    
    public String getBienAdresse() {
        return bienAdresse;
    }
    
    public void setBienAdresse(String bienAdresse) {
        this.bienAdresse = bienAdresse;
    }
    
    public Long getLocataireId() {
        return locataireId;
    }
    
    public void setLocataireId(Long locataireId) {
        this.locataireId = locataireId;
    }
    
    public String getLocataireNom() {
        return locataireNom;
    }
    
    public void setLocataireNom(String locataireNom) {
        this.locataireNom = locataireNom;
    }
    
    public String getLocatairePrenom() {
        return locatairePrenom;
    }
    
    public void setLocatairePrenom(String locatairePrenom) {
        this.locatairePrenom = locatairePrenom;
    }
    
    public Long getBailleurId() {
        return bailleurId;
    }
    
    public void setBailleurId(Long bailleurId) {
        this.bailleurId = bailleurId;
    }
    
    public String getBailleurNom() {
        return bailleurNom;
    }
    
    public void setBailleurNom(String bailleurNom) {
        this.bailleurNom = bailleurNom;
    }
    
    public String getBailleurPrenom() {
        return bailleurPrenom;
    }
    
    public void setBailleurPrenom(String bailleurPrenom) {
        this.bailleurPrenom = bailleurPrenom;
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
}