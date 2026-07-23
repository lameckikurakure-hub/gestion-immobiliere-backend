package com.example.gestionimmobilier.dtos;
import com.example.gestionimmobilier.entities.TypeBien;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BienRequestDTO {
    
    @NotBlank(message = "La référence est obligatoire")
    private String reference;
    
    @NotNull(message = "Le type de bien est obligatoire")
    private TypeBien typeBien;
    
    @NotNull(message = "La surface est obligatoire")
    @Positive(message = "La surface doit être positive")
    private Double surfaceM2;
    
    @Positive(message = "Le nombre de pièces doit être positif")
    private Integer nombrePieces;
    
    @NotBlank(message = "L'adresse est obligatoire")
    private String adresse;
    
    @NotBlank(message = "Le code postal est obligatoire")
    private String codePostal;
    
    @NotBlank(message = "La ville est obligatoire")
    private String ville;
    
    private Character dpe;
    
    private Double prixVente;
    
    private Double loyerMensuel;
    
    @NotNull(message = "Le propriétaire est obligatoire")
    private Long proprietaireId;
    
    @NotNull(message = "L'agent est obligatoire")
    private Long agentId;
    
    // Constructeurs
    public BienRequestDTO() {}
    
    // Getters et Setters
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
    
    public Long getProprietaireId() {
        return proprietaireId;
    }
    
    public void setProprietaireId(Long proprietaireId) {
        this.proprietaireId = proprietaireId;
    }
    
    public Long getAgentId() {
        return agentId;
    }
    
    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }
}