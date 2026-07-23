package com.example.gestionimmobilier.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class HistoriqueStatutRequestDTO {
    
    @NotNull(message = "L'ID du bien est obligatoire")
    private Long bienId;
    
    @NotBlank(message = "L'ancien statut est obligatoire")
    private String ancienStatut;
    
    @NotBlank(message = "Le nouveau statut est obligatoire")
    private String nouveauStatut;
    
    @NotNull(message = "L'ID de l'utilisateur est obligatoire")
    private Long utilisateurId;
    
    // Constructeurs
    public HistoriqueStatutRequestDTO() {}
    
    // Getters et Setters
    public Long getBienId() {
        return bienId;
    }
    
    public void setBienId(Long bienId) {
        this.bienId = bienId;
    }
    
    public String getAncienStatut() {
        return ancienStatut;
    }
    
    public void setAncienStatut(String ancienStatut) {
        this.ancienStatut = ancienStatut;
    }
    
    public String getNouveauStatut() {
        return nouveauStatut;
    }
    
    public void setNouveauStatut(String nouveauStatut) {
        this.nouveauStatut = nouveauStatut;
    }
    
    public Long getUtilisateurId() {
        return utilisateurId;
    }
    
    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }
}