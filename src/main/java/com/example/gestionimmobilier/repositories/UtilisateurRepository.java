package com.example.gestionimmobilier.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.gestionimmobilier.entities.Role;
import com.example.gestionimmobilier.entities.Utilisateur;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    
    // Trouver un utilisateur par son email (pour l'authentification)
    Optional<Utilisateur> findByEmail(String email);
    
    // Vérifier si un email existe déjà
    boolean existsByEmail(String email);
    
    // Compter les utilisateurs par rôle
    long countByRole(Role role);
    
    // Trouver tous les utilisateurs par rôle
    List<Utilisateur> findByRole(Role role);
    
    // Trouver les utilisateurs par nom (recherche partielle)
    List<Utilisateur> findByNomContainingIgnoreCase(String nom);
    
    // Trouver les agents (pour l'assignation des biens)
    @Query("SELECT u FROM Utilisateur u WHERE u.role = :role")
    List<Utilisateur> findAgents(@Param("role") Role role);
    
    // Compter le nombre total d'agents
    @Query("SELECT COUNT(u) FROM Utilisateur u WHERE u.role = 'AGENT'")
    long countAgents();
}