package com.example.gestionimmobilier.dtos;

import java.time.LocalDate;

public class EcheancierResponseDTO {
    
    private Long id;
    private Long locationId;
    private String bienReference;
    private String locataireNom;
    private LocalDate moisAnnee;
    private Double montantDu;
    private Boolean paye;
    private LocalDate datePaiement;
    
    // Constructeurs
    public EcheancierResponseDTO() {}
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getLocationId() {
        return locationId;
    }
    
    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }
    
    public String getBienReference() {
        return bienReference;
    }
    
    public void setBienReference(String bienReference) {
        this.bienReference = bienReference;
    }
    
    public String getLocataireNom() {
        return locataireNom;
    }
    
    public void setLocataireNom(String locataireNom) {
        this.locataireNom = locataireNom;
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