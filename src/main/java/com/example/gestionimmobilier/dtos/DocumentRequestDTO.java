package com.example.gestionimmobilier.dtos;

import com.example.gestionimmobilier.entities.TypeDocument;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DocumentRequestDTO {
    
    @NotBlank(message = "Le nom du document est obligatoire")
    private String nom;
    
    @NotNull(message = "Le type de document est obligatoire")
    private TypeDocument typeDocument;
    
    private String cheminFichier;
    
    private Long bienId;
    private Long venteId;
    private Long locationId;
    
    // Constructeurs
    public DocumentRequestDTO() {}
    
    // Getters et Setters
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public TypeDocument getTypeDocument() {
        return typeDocument;
    }
    
    public void setTypeDocument(TypeDocument typeDocument) {
        this.typeDocument = typeDocument;
    }
    
    public String getCheminFichier() {
        return cheminFichier;
    }
    
    public void setCheminFichier(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }
    
    public Long getBienId() {
        return bienId;
    }
    
    public void setBienId(Long bienId) {
        this.bienId = bienId;
    }
    
    public Long getVenteId() {
        return venteId;
    }
    
    public void setVenteId(Long venteId) {
        this.venteId = venteId;
    }
    
    public Long getLocationId() {
        return locationId;
    }
    
    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }
}