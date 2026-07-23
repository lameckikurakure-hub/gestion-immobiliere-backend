package com.example.gestionimmobilier.entities;


import jakarta.persistence.*;

@Entity
@Table(name = "client_roles")
public class ClientRole {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
    
    @Column(nullable = false, length = 50)
    private String role; // ACQUEREUR, VENDEUR, LOCATAIRE, BAILLEUR
    
    // =============================================
    // CONSTRUCTEURS
    // =============================================
    
    public ClientRole() {}
    
    public ClientRole(Long id, Client client, String role) {
        this.id = id;
        this.client = client;
        this.role = role;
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
    
    public Client getClient() {
        return client;
    }
    
    public void setClient(Client client) {
        this.client = client;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
}