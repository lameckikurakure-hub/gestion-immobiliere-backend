package com.example.gestionimmobilier.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ClientRoleDTO {
    
    @NotNull(message = "L'ID du client est obligatoire")
    private Long clientId;
    
    @NotBlank(message = "Le rôle est obligatoire")
    private String role; // ACQUEREUR, VENDEUR, LOCATAIRE, BAILLEUR
    
    // Constructeurs
    public ClientRoleDTO() {}
    
    public ClientRoleDTO(Long clientId, String role) {
        this.clientId = clientId;
        this.role = role;
    }
    
    // Getters et Setters
    public Long getClientId() {
        return clientId;
    }
    
    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
}