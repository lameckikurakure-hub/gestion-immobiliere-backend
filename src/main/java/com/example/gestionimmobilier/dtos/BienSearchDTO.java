package com.example.gestionimmobilier.dtos;

import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.TypeBien;

public class BienSearchDTO {
    
    private TypeBien typeBien;
    private String ville;
    private StatutBien statut;
    private Double prixMin;
    private Double prixMax;
    private Double surfaceMin;
    private Double surfaceMax;
    
    // Constructeurs
    public BienSearchDTO() {}
    
    // Getters et Setters
    public TypeBien getTypeBien() {
        return typeBien;
    }
    
    public void setTypeBien(TypeBien typeBien) {
        this.typeBien = typeBien;
    }
    
    public String getVille() {
        return ville;
    }
    
    public void setVille(String ville) {
        this.ville = ville;
    }
    
    public StatutBien getStatut() {
        return statut;
    }
    
    public void setStatut(StatutBien statut) {
        this.statut = statut;
    }
    
    public Double getPrixMin() {
        return prixMin;
    }
    
    public void setPrixMin(Double prixMin) {
        this.prixMin = prixMin;
    }
    
    public Double getPrixMax() {
        return prixMax;
    }
    
    public void setPrixMax(Double prixMax) {
        this.prixMax = prixMax;
    }
    
    public Double getSurfaceMin() {
        return surfaceMin;
    }
    
    public void setSurfaceMin(Double surfaceMin) {
        this.surfaceMin = surfaceMin;
    }
    
    public Double getSurfaceMax() {
        return surfaceMax;
    }
    
    public void setSurfaceMax(Double surfaceMax) {
        this.surfaceMax = surfaceMax;
    }
}