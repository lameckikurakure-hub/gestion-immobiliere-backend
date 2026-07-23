package com.example.gestionimmobilier.services;


import java.util.List;

import com.example.gestionimmobilier.dtos.RegisterRequestDTO;
import com.example.gestionimmobilier.dtos.UtilisateurResponseDTO;
import com.example.gestionimmobilier.entities.Role;
import com.example.gestionimmobilier.entities.Utilisateur;

public interface UtilisateurService {
    
    // Authentification
    Utilisateur findByEmail(String email);
    boolean emailExists(String email);
    
    // Gestion des utilisateurs
    Utilisateur register(RegisterRequestDTO dto);
    Utilisateur createAgent(RegisterRequestDTO dto);
    Utilisateur createAdmin(RegisterRequestDTO dto);
    UtilisateurResponseDTO getUtilisateurById(Long id);
    List<UtilisateurResponseDTO> getAllUtilisateurs();
    List<UtilisateurResponseDTO> getUtilisateursByRole(Role role);
    UtilisateurResponseDTO updateUtilisateur(Long id, RegisterRequestDTO dto);
    void deleteUtilisateur(Long id);
    
    // Statistiques
    long countAgents();
    long countAdmins();
}