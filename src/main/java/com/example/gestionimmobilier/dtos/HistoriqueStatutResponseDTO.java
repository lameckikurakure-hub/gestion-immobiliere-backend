package com.example.gestionimmobilier.dtos;


import java.time.LocalDateTime;

public class HistoriqueStatutResponseDTO {
    
    private Long id;
    private Long bienId;
    private String bienReference;
    private String ancienStatut;
    private String nouveauStatut;
    private LocalDateTime dateChangement;
    private String utilisateurNom;
    private String utilisateurEmail;
    
    // Constructeurs
    public HistoriqueStatutResponseDTO() {}
    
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
    
    public LocalDateTime getDateChangement() {
        return dateChangement;
    }
    
    public void setDateChangement(LocalDateTime dateChangement) {
        this.dateChangement = dateChangement;
    }
    
    public String getUtilisateurNom() {
        return utilisateurNom;
    }
    
    public void setUtilisateurNom(String utilisateurNom) {
        this.utilisateurNom = utilisateurNom;
    }
    
    public String getUtilisateurEmail() {
        return utilisateurEmail;
    }
    
    public void setUtilisateurEmail(String utilisateurEmail) {
        this.utilisateurEmail = utilisateurEmail;
    }
}