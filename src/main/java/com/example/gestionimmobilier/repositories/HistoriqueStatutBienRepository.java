package com.example.gestionimmobilier.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.gestionimmobilier.entities.HistoriqueStatutBien;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HistoriqueStatutBienRepository extends JpaRepository<HistoriqueStatutBien, Long> {
    
    // Trouver l'historique d'un bien
    List<HistoriqueStatutBien> findByBienIdOrderByDateChangementDesc(Long bienId);
    
    // Trouver l'historique d'un bien entre deux dates
    List<HistoriqueStatutBien> findByBienIdAndDateChangementBetween(Long bienId, LocalDateTime debut, LocalDateTime fin);
    
    // Trouver les changements de statut par utilisateur
    List<HistoriqueStatutBien> findByUtilisateurId(Long utilisateurId);
    
    // Trouver les derniers changements pour tous les biens
    @Query("SELECT h FROM HistoriqueStatutBien h WHERE h.dateChangement IN (" +
           "SELECT MAX(h2.dateChangement) FROM HistoriqueStatutBien h2 WHERE h2.bien.id = h.bien.id GROUP BY h2.bien.id" +
           ")")
    List<HistoriqueStatutBien> findDerniersStatuts();
    
    // Trouver le dernier changement d'un bien
    @Query("SELECT h FROM HistoriqueStatutBien h WHERE h.bien.id = :bienId ORDER BY h.dateChangement DESC LIMIT 1")
    HistoriqueStatutBien findDernierStatutByBienId(@Param("bienId") Long bienId);
    
    // Compter les changements pour un bien
    long countByBienId(Long bienId);
    
    // Trouver les changements par ancien statut
    List<HistoriqueStatutBien> findByAncienStatut(String ancienStatut);
    
    // Trouver les changements par nouveau statut
    List<HistoriqueStatutBien> findByNouveauStatut(String nouveauStatut);
    
    // Trouver les changements des 7 derniers jours
    @Query("SELECT h FROM HistoriqueStatutBien h WHERE h.dateChangement >= :date")
    List<HistoriqueStatutBien> findRecentChanges(@Param("date") LocalDateTime date);
}