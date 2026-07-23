package com.example.gestionimmobilier.dtos;

import java.time.LocalDateTime;

import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.TypeBien;

public class BienResponseDTO {
    
    private Long id;
    private String reference;
    private TypeBien typeBien;
    private Double surfaceM2;
    private Integer nombrePieces;
    private String adresse;
    private String codePostal;
    private String ville;
    private Character dpe;
    private Double prixVente;
    private Double loyerMensuel;
    private StatutBien statut;
    private String proprietaireNom;
    private Long proprietaireId;
    private String agentNom;
    private Long agentId;
    private LocalDateTime dateCreation;
    
    // Constructeurs
    public BienResponseDTO() {}
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getReference() {
        return reference;
    }
    
    public void setReference(String reference) {
        this.reference = reference;
    }
    
    public TypeBien getTypeBien() {
        return typeBien;
    }
    
    public void setTypeBien(TypeBien typeBien) {
        this.typeBien = typeBien;
    }
    
    public Double getSurfaceM2() {
        return surfaceM2;
    }
    
    public void setSurfaceM2(Double surfaceM2) {
        this.surfaceM2 = surfaceM2;
    }
    
    public Integer getNombrePieces() {
        return nombrePieces;
    }
    
    public void setNombrePieces(Integer nombrePieces) {
        this.nombrePieces = nombrePieces;
    }
    
    public String getAdresse() {
        return adresse;
    }
    
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    
    public String getCodePostal() {
        return codePostal;
    }
    
    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }
    
    public String getVille() {
        return ville;
    }
    
    public void setVille(String ville) {
        this.ville = ville;
    }
    
    public Character getDpe() {
        return dpe;
    }
    
    public void setDpe(Character dpe) {
        this.dpe = dpe;
    }
    
    public Double getPrixVente() {
        return prixVente;
    }
    
    public void setPrixVente(Double prixVente) {
        this.prixVente = prixVente;
    }
    
    public Double getLoyerMensuel() {
        return loyerMensuel;
    }
    
    public void setLoyerMensuel(Double loyerMensuel) {
        this.loyerMensuel = loyerMensuel;
    }
    
    public StatutBien getStatut() {
        return statut;
    }
    
    public void setStatut(StatutBien statut) {
        this.statut = statut;
    }
    
    public String getProprietaireNom() {
        return proprietaireNom;
    }
    
    public void setProprietaireNom(String proprietaireNom) {
        this.proprietaireNom = proprietaireNom;
    }
    
    public Long getProprietaireId() {
        return proprietaireId;
    }
    
    public void setProprietaireId(Long proprietaireId) {
        this.proprietaireId = proprietaireId;
    }
    
    public String getAgentNom() {
        return agentNom;
    }
    
    public void setAgentNom(String agentNom) {
        this.agentNom = agentNom;
    }
    
    public Long getAgentId() {
        return agentId;
    }
    
    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
}