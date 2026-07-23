package com.example.gestionimmobilier.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.gestionimmobilier.entities.Paiement;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    
    // Trouver tous les paiements d'une vente
    List<Paiement> findByReferenceVenteId(Long venteId);
    
    // Trouver tous les paiements d'une location
    List<Paiement> findByReferenceLocationId(Long locationId);
    
    // Trouver les paiements entre deux dates
    List<Paiement> findByDatePaiementBetween(LocalDate debut, LocalDate fin);
    
    // Trouver les paiements par mode de paiement
    List<Paiement> findByModePaiement(String modePaiement);
    
    // Trouver les paiements de loyer (par location)
    @Query("SELECT p FROM Paiement p WHERE p.referenceLocation.id = :locationId")
    List<Paiement> findPaiementsByLocationId(@Param("locationId") Long locationId);
    
    // Trouver les paiements d'acompte (par vente)
    @Query("SELECT p FROM Paiement p WHERE p.referenceVente.id = :venteId")
    List<Paiement> findPaiementsByVenteId(@Param("venteId") Long venteId);
    
    // Calculer le total des paiements pour une vente
    @Query("SELECT COALESCE(SUM(p.montant), 0) FROM Paiement p WHERE p.referenceVente.id = :venteId")
    Double sumByReferenceVenteId(@Param("venteId") Long venteId);
    
    // Calculer le total des paiements pour une location
    @Query("SELECT COALESCE(SUM(p.montant), 0) FROM Paiement p WHERE p.referenceLocation.id = :locationId")
    Double sumByReferenceLocationId(@Param("locationId") Long locationId);
    
    // Trouver les paiements du jour
    @Query("SELECT p FROM Paiement p WHERE p.datePaiement = CURRENT_DATE")
    List<Paiement> findPaiementsDuJour();
    
    // Trouver les paiements du mois
    @Query("SELECT p FROM Paiement p WHERE MONTH(p.datePaiement) = MONTH(CURRENT_DATE) AND YEAR(p.datePaiement) = YEAR(CURRENT_DATE)")
    List<Paiement> findPaiementsDuMois();
}