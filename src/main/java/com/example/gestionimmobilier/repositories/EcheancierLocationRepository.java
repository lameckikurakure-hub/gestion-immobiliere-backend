package com.example.gestionimmobilier.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.entities.EcheancierLocation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EcheancierLocationRepository extends JpaRepository<EcheancierLocation, Long> {
    
    // Trouver tous les échéanciers d'une location
    List<EcheancierLocation> findByLocationIdOrderByMoisAnneeAsc(Long locationId);
    
    // Trouver les échéances impayées d'une location
    @Query("SELECT e FROM EcheancierLocation e WHERE e.location.id = :locationId AND e.paye = false")
    List<EcheancierLocation> findImpayesByLocationId(@Param("locationId") Long locationId);
    
    // Trouver les échéances impayées pour toutes les locations actives
    @Query("SELECT e FROM EcheancierLocation e WHERE e.paye = false AND e.moisAnnee < CURRENT_DATE")
    List<EcheancierLocation> findImpayesEnRetard();
    
    // Compter les impayés d'une location
    long countByLocationIdAndPayeFalse(Long locationId);
    
    // Marquer une échéance comme payée
    @Modifying
    @Transactional
    @Query("UPDATE EcheancierLocation e SET e.paye = true, e.datePaiement = :datePaiement WHERE e.id = :id")
    void marquerPayee(@Param("id") Long id, @Param("datePaiement") LocalDate datePaiement);
    
    // Supprimer tous les échéanciers d'une location
    @Modifying
    @Transactional
    @Query("DELETE FROM EcheancierLocation e WHERE e.location.id = :locationId")
    void deleteByLocationId(@Param("locationId") Long locationId);
    
    // Trouver les échéances impayées par locataire
    @Query("SELECT e FROM EcheancierLocation e WHERE e.location.locataire.id = :locataireId AND e.paye = false")
    List<EcheancierLocation> findImpayesByLocataireId(@Param("locataireId") Long locataireId);
    
    // Trouver les échéances par mois/année
    @Query("SELECT e FROM EcheancierLocation e WHERE MONTH(e.moisAnnee) = :mois AND YEAR(e.moisAnnee) = :annee")
    List<EcheancierLocation> findByMoisEtAnnee(@Param("mois") Integer mois, @Param("annee") Integer annee);
}