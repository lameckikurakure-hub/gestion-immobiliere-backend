package com.example.gestionimmobilier.dtos;

import com.example.gestionimmobilier.entities.TypeClient;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ClientRequestDTO {
    
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
    
    private String prenom;
    
    private String telephone;
    
    @Email(message = "Format d'email invalide")
    private String email;
    
    private String adresse;
    
    @NotNull(message = "Le type de client est obligatoire")
    private TypeClient typeClient;
    
    // Constructeurs
    public ClientRequestDTO() {}
    
    // Getters et Setters
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getAdresse() {
        return adresse;
    }
    
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    
    public TypeClient getTypeClient() {
        return typeClient;
    }
    
    public void setTypeClient(TypeClient typeClient) {
        this.typeClient = typeClient;
    }
}