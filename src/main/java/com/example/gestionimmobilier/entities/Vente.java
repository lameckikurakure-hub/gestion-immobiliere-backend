package com.example.gestionimmobilier.entities;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventes")
public class Vente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "bien_id", nullable = false, unique = true)
    private Bien bien;
    
    @ManyToOne
    @JoinColumn(name = "acquereur_id", nullable = false)
    private Client acquereur;
    
    @Column(name = "prix_final", nullable = false)
    private Double prixFinal;
    
    @Column(name = "commission")
    private Double commission = 0.0;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutVente statut = StatutVente.OFFRE;
    
    @Column(name = "date_offre")
    private LocalDateTime dateOffre = LocalDateTime.now();
    
    @Column(name = "date_compromis")
    private LocalDate dateCompromis;
    
    @Column(name = "date_acte")
    private LocalDate dateActe;
    
    // =============================================
    // CONSTRUCTEURS
    // =============================================
    
    public Vente() {}
    
    public Vente(Long id, Bien bien, Client acquereur, Double prixFinal, Double commission,
                 StatutVente statut, LocalDateTime dateOffre, LocalDate dateCompromis, LocalDate dateActe) {
        this.id = id;
        this.bien = bien;
        this.acquereur = acquereur;
        this.prixFinal = prixFinal;
        this.commission = commission;
        this.statut = statut;
        this.dateOffre = dateOffre;
        this.dateCompromis = dateCompromis;
        this.dateActe = dateActe;
    }
    
    // =============================================
    // GETTERS ET SETTERS
    // =============================================
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Bien getBien() {
        return bien;
    }
    
    public void setBien(Bien bien) {
        this.bien = bien;
    }
    
    public Client getAcquereur() {
        return acquereur;
    }
    
    public void setAcquereur(Client acquereur) {
        this.acquereur = acquereur;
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
    
    // =============================================
    // toString
    // =============================================
    
    @Override
    public String toString() {
        return "Vente{" +
                "id=" + id +
                ", bien=" + bien.getReference() +
                ", acquereur=" + acquereur.getNom() +
                ", prixFinal=" + prixFinal +
                ", statut=" + statut +
                '}';
    }
}