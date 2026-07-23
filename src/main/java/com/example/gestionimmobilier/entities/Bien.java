package com.example.gestionimmobilier.entities;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "biens")
public class Bien {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String reference;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "type_bien", nullable = false)
    private TypeBien typeBien;
    
    @Column(name = "surface_m2", nullable = false)
    private Double surfaceM2;
    
    @Column(name = "nombre_pieces")
    private Integer nombrePieces;
    
    @Column(nullable = false, length = 255)
    private String adresse;
    
    @Column(name = "code_postal", nullable = false, length = 10)
    private String codePostal;
    
    @Column(nullable = false, length = 100)
    private String ville;
    
    @Column(length = 1)
    private Character dpe;
    
    @Column(name = "prix_vente")
    private Double prixVente;
    
    @Column(name = "loyer_mensuel")
    private Double loyerMensuel;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutBien statut = StatutBien.DISPONIBLE;
    
    @ManyToOne
    @JoinColumn(name = "proprietaire_id", nullable = false)
    private Client proprietaire;
    
    @ManyToOne
    @JoinColumn(name = "agent_id", nullable = false)
    private Utilisateur agent;
    
    @Column(name = "date_creation")
    private LocalDateTime dateCreation = LocalDateTime.now();
    
    // =============================================
    // CONSTRUCTEURS
    // =============================================
    
    public Bien() {}
    
    public Bien(Long id, String reference, TypeBien typeBien, Double surfaceM2, Integer nombrePieces,
                String adresse, String codePostal, String ville, Character dpe, Double prixVente,
                Double loyerMensuel, StatutBien statut, Client proprietaire, Utilisateur agent,
                LocalDateTime dateCreation) {
        this.id = id;
        this.reference = reference;
        this.typeBien = typeBien;
        this.surfaceM2 = surfaceM2;
        this.nombrePieces = nombrePieces;
        this.adresse = adresse;
        this.codePostal = codePostal;
        this.ville = ville;
        this.dpe = dpe;
        this.prixVente = prixVente;
        this.loyerMensuel = loyerMensuel;
        this.statut = statut;
        this.proprietaire = proprietaire;
        this.agent = agent;
        this.dateCreation = dateCreation;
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
    
    public Client getProprietaire() {
        return proprietaire;
    }
    
    public void setProprietaire(Client proprietaire) {
        this.proprietaire = proprietaire;
    }
    
    public Utilisateur getAgent() {
        return agent;
    }
    
    public void setAgent(Utilisateur agent) {
        this.agent = agent;
    }
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    // =============================================
    // toString
    // =============================================
    
    @Override
    public String toString() {
        return "Bien{" +
                "id=" + id +
                ", reference='" + reference + '\'' +
                ", typeBien=" + typeBien +
                ", surfaceM2=" + surfaceM2 +
                ", adresse='" + adresse + '\'' +
                ", ville='" + ville + '\'' +
                ", statut=" + statut +
                '}';
    }
}