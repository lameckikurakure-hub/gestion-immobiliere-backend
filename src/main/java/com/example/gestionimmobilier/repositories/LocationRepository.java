package com.example.gestionimmobilier.repositories;

import com.example.gestionimmobilier.entities.Location;  // ← BON IMPORT !!!
import com.example.gestionimmobilier.entities.StatutLocation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {  // ← Location de votre entité !
    
    // Trouver une location par bien
    Optional<Location> findByBienId(Long bienId);
    
    // Trouver les locations par statut
    List<Location> findByStatut(StatutLocation statut);
    
    // Trouver les locations actives
    @Query("SELECT l FROM Location l WHERE l.statut = 'ACTIF'")
    List<Location> findLocationsActives();
    
    // Trouver les locations d'un locataire
    List<Location> findByLocataireId(Long locataireId);
    
    // Trouver les locations d'un bailleur
    List<Location> findByBailleurId(Long bailleurId);
    
    // Compter les locations par statut
    long countByStatut(StatutLocation statut);
    
    // Vérifier si un bien est déjà loué
    boolean existsByBienId(Long bienId);
    
    // Trouver les locations qui expirent dans les 30 jours
    @Query("SELECT l FROM Location l WHERE l.dateFin BETWEEN CURRENT_DATE AND :dateLimite AND l.statut = 'ACTIF'")
    List<Location> findLocationsExpirantBientot(@Param("dateLimite") LocalDate dateLimite);
    
    // Trouver les locations par agent
    @Query("SELECT l FROM Location l WHERE l.bien.agent.id = :agentId")
    List<Location> findByAgentId(@Param("agentId") Long agentId);
    
    // Compter les locations actives par agent
    @Query("SELECT COUNT(l) FROM Location l WHERE l.bien.agent.id = :agentId AND l.statut = 'ACTIF'")
    long countActiveByAgentId(@Param("agentId") Long agentId);
    
    // Trouver les locations avec impayés
    @Query("SELECT l FROM Location l WHERE l.statut = 'ACTIF' AND EXISTS (" +
           "SELECT e FROM EcheancierLocation e WHERE e.location.id = l.id AND e.paye = false AND e.moisAnnee < CURRENT_DATE" +
           ")")
    List<Location> findLocationsWithImpayes();
}