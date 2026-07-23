package com.example.gestionimmobilier.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.gestionimmobilier.entities.StatutVente;
import com.example.gestionimmobilier.entities.Vente;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface VenteRepository extends JpaRepository<Vente, Long> {
    
    // Trouver une vente par bien
    Optional<Vente> findByBienId(Long bienId);
    
    // Trouver toutes les ventes par statut
    List<Vente> findByStatut(StatutVente statut);
    
    // Trouver les ventes d'un acquéreur
    List<Vente> findByAcquereurId(Long acquereurId);
    
    // Compter les ventes par statut
    long countByStatut(StatutVente statut);
    
    // Ventes du mois (pour le tableau de bord)
    @Query("SELECT v FROM Vente v WHERE MONTH(v.dateOffre) = MONTH(CURRENT_DATE) AND YEAR(v.dateOffre) = YEAR(CURRENT_DATE)")
    List<Vente> findVentesDuMois();
    
    // Ventes entre deux dates
    @Query("SELECT v FROM Vente v WHERE v.dateOffre BETWEEN :debut AND :fin")
    List<Vente> findVentesBetweenDates(@Param("debut") LocalDateTime debut, @Param("fin") LocalDateTime fin);
    
    // Vérifier si un bien est déjà vendu
    boolean existsByBienId(Long bienId);
    
    // Trouver les ventes avec acte signé (pour les statistiques)
    @Query("SELECT v FROM Vente v WHERE v.statut = 'ACTE'")
    List<Vente> findVentesFinalisees();
    
    // Compter les ventes totales par agent
    @Query("SELECT COUNT(v) FROM Vente v WHERE v.bien.agent.id = :agentId")
    long countByAgentId(@Param("agentId") Long agentId);
    
    // Compter les ventes finalisées dans le mois (pour le tableau de bord)
    @Query("SELECT COUNT(v) FROM Vente v WHERE v.statut = 'ACTE' " +
           "AND MONTH(v.dateActe) = MONTH(CURRENT_DATE) AND YEAR(v.dateActe) = YEAR(CURRENT_DATE)")
    long countVentesFinaliseesDuMois();
    
    // Trouver les ventes par agent
    List<Vente> findByBienAgentId(Long agentId);
    
    // Trouver les ventes avec commissions à récupérer
    @Query("SELECT v FROM Vente v WHERE v.commission > 0 AND v.statut = 'ACTE'")
    List<Vente> findVentesWithCommission();
}