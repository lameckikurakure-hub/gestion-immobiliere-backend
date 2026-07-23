package com.example.gestionimmobilier.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historique_statut_bien")
public class HistoriqueStatutBien {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "bien_id", nullable = false)
    private Bien bien;
    
    @Column(name = "ancien_statut", length = 50)
    private String ancienStatut;
    
    @Column(name = "nouveau_statut", nullable = false, length = 50)
    private String nouveauStatut;
    
    @Column(name = "date_changement")
    private LocalDateTime dateChangement = LocalDateTime.now();
    
    @ManyToOne
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;
    
    // =============================================
    // CONSTRUCTEURS
    // =============================================
    
    public HistoriqueStatutBien() {}
    
    public HistoriqueStatutBien(Long id, Bien bien, String ancienStatut, String nouveauStatut,
                                LocalDateTime dateChangement, Utilisateur utilisateur) {
        this.id = id;
        this.bien = bien;
        this.ancienStatut = ancienStatut;
        this.nouveauStatut = nouveauStatut;
        this.dateChangement = dateChangement;
        this.utilisateur = utilisateur;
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
    
    public Utilisateur getUtilisateur() {
        return utilisateur;
    }
    
    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }
}