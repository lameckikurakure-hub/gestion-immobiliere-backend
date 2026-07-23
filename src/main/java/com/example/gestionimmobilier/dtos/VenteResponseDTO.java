package com.example.gestionimmobilier.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.gestionimmobilier.entities.StatutVente;

public class VenteResponseDTO {
    
    private Long id;
    private Long bienId;
    private String bienReference;
    private String bienAdresse;
    private Long acquereurId;
    private String acquereurNom;
    private String acquereurPrenom;
    private Double prixFinal;
    private Double commission;
    private StatutVente statut;
    private LocalDateTime dateOffre;
    private LocalDate dateCompromis;
    private LocalDate dateActe;
    
    // Constructeurs
    public VenteResponseDTO() {}
    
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
    
    public Long getAcquereurId() {
        return acquereurId;
    }
    
    public void setAcquereurId(Long acquereurId) {
        this.acquereurId = acquereurId;
    }
    
    public String getAcquereurNom() {
        return acquereurNom;
    }
    
    public void setAcquereurNom(String acquereurNom) {
        this.acquereurNom = acquereurNom;
    }
    
    public String getAcquereurPrenom() {
        return acquereurPrenom;
    }
    
    public void setAcquereurPrenom(String acquereurPrenom) {
        this.acquereurPrenom = acquereurPrenom;
    }
    
    public Double getPrixFinal() {
        return prixFinal;
    }
    
    public void setPrixFinal(Double prixFinal) {
        this.prixFinal = prixFinal;
    }
    
    public Double getCommission() {
        return commission;
    }
    
    public void setCommission(Double commission) {
        this.commission = commission;
    }
    
    public StatutVente getStatut() {
        return statut;
    }
    
    public void setStatut(StatutVente statut) {
        this.statut = statut;
    }
    
    public LocalDateTime getDateOffre() {
        return dateOffre;
    }
    
    public void setDateOffre(LocalDateTime dateOffre) {
        this.dateOffre = dateOffre;
    }
    
    public LocalDate getDateCompromis() {
        return dateCompromis;
    }
    
    public void setDateCompromis(LocalDate dateCompromis) {
        this.dateCompromis = dateCompromis;
    }
    
    public LocalDate getDateActe() {
        return dateActe;
    }
    
    public void setDateActe(LocalDate dateActe) {
        this.dateActe = dateActe;
    }
}