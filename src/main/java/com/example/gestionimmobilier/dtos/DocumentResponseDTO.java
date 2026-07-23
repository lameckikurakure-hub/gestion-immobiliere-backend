package com.example.gestionimmobilier.dtos;

import java.time.LocalDateTime;

import com.example.gestionimmobilier.entities.TypeDocument;

public class DocumentResponseDTO {
    
    private Long id;
    private String nom;
    private TypeDocument typeDocument;
    private String cheminFichier;
    private LocalDateTime dateCreation;
    private String elementConcerne; // Description du bien/vente/location associé
    
    // Constructeurs
    public DocumentResponseDTO() {}
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    public String getElementConcerne() {
        return elementConcerne;
    }
    
    public void setElementConcerne(String elementConcerne) {
        this.elementConcerne = elementConcerne;
    }
}