package com.example.gestionimmobilier.dtos;
import java.time.LocalDateTime;

import com.example.gestionimmobilier.entities.Role;

public class UtilisateurResponseDTO {
    
    private Long id;
    private String nom;
    private String email;
    private Role role;
    private LocalDateTime dateCreation;
    
    // Constructeurs
    public UtilisateurResponseDTO() {}
    
    public UtilisateurResponseDTO(Long id, String nom, String email, Role role, LocalDateTime dateCreation) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.role = role;
        this.dateCreation = dateCreation;
    }
    
    // Getters et Setters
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
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public Role getRole() {
        return role;
    }
    
    public void setRole(Role role) {
        this.role = role;
    }
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
}