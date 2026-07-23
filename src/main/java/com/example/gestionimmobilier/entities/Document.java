package com.example.gestionimmobilier.entities;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "documents")
public class Document {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 255)
    private String nom;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "type_document", nullable = false)
    private TypeDocument typeDocument;
    
    @Column(name = "chemin_fichier", length = 500)
    private String cheminFichier;
    
    @Column(name = "date_creation")
    private LocalDateTime dateCreation = LocalDateTime.now();
    
    @ManyToOne
    @JoinColumn(name = "bien_id")
    private Bien bien;
    
    @ManyToOne
    @JoinColumn(name = "vente_id")
    private Vente vente;
    
    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;
    
    // =============================================
    // CONSTRUCTEURS
    // =============================================
    
    public Document() {}
    
    public Document(Long id, String nom, TypeDocument typeDocument, String cheminFichier,
                    LocalDateTime dateCreation, Bien bien, Vente vente, Location location) {
        this.id = id;
        this.nom = nom;
        this.typeDocument = typeDocument;
        this.cheminFichier = cheminFichier;
        this.dateCreation = dateCreation;
        this.bien = bien;
        this.vente = vente;
        this.location = location;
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
    
    public Bien getBien() {
        return bien;
    }
    
    public void setBien(Bien bien) {
        this.bien = bien;
    }
    
    public Vente getVente() {
        return vente;
    }
    
    public void setVente(Vente vente) {
        this.vente = vente;
    }
    
    public Location getLocation() {
        return location;
    }
    
    public void setLocation(Location location) {
        this.location = location;
    }
}