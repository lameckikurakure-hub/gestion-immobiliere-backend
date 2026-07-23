package com.example.gestionimmobilier.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.gestionimmobilier.entities.Bien;
import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.TypeBien;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BienRepository extends JpaRepository<Bien, Long> {
    
    // Trouver un bien par sa référence
    Optional<Bien> findByReference(String reference);
    
    // Vérifier si une référence existe déjà
    boolean existsByReference(String reference);
    
    // Trouver les biens par statut
    List<Bien> findByStatut(StatutBien statut);
    
    // Trouver les biens par type
    List<Bien> findByTypeBien(TypeBien typeBien);
    
    // Trouver les biens par agent
    List<Bien> findByAgentId(Long agentId);
    
    // Trouver les biens par propriétaire
    List<Bien> findByProprietaireId(Long proprietaireId);
    
    // Trouver les biens par ville
    List<Bien> findByVilleContainingIgnoreCase(String ville);
    
    // Trouver les biens disponibles (pour vente ou location)
    @Query("SELECT b FROM Bien b WHERE b.statut = 'DISPONIBLE'")
    List<Bien> findBiensDisponibles();
    
    // Trouver les biens à vendre (disponibles ou en offre)
    @Query("SELECT b FROM Bien b WHERE b.prixVente IS NOT NULL AND b.statut IN ('DISPONIBLE', 'EN_OFFRE')")
    List<Bien> findBiensAVendre();
    
    // Trouver les biens à louer (disponibles et avec loyer défini)
    @Query("SELECT b FROM Bien b WHERE b.loyerMensuel IS NOT NULL AND b.statut = 'DISPONIBLE'")
    List<Bien> findBiensALouer();
    
    // Trouver les biens avec leurs prix de vente dans une fourchette
    @Query("SELECT b FROM Bien b WHERE b.prixVente BETWEEN :prixMin AND :prixMax AND b.statut IN ('DISPONIBLE', 'EN_OFFRE')")
    List<Bien> findBiensByPrixVenteBetween(@Param("prixMin") Double prixMin, @Param("prixMax") Double prixMax);
    
    // Trouver les biens par surface (min et max)
    @Query("SELECT b FROM Bien b WHERE b.surfaceM2 BETWEEN :surfaceMin AND :surfaceMax")
    List<Bien> findBiensBySurfaceBetween(@Param("surfaceMin") Double surfaceMin, @Param("surfaceMax") Double surfaceMax);
    
    // Compter les biens par statut
    long countByStatut(StatutBien statut);
    
    // Compter les biens par type
    long countByTypeBien(TypeBien typeBien);
    
    // Trouver les biens récemment ajoutés (derniers 30 jours)
    @Query("SELECT b FROM Bien b WHERE b.dateCreation >= :dateLimite")
    List<Bien> findRecentBiens(@Param("dateLimite") LocalDateTime dateLimite);
    
    // Trouver les biens par agent avec statut
    List<Bien> findByAgentIdAndStatut(Long agentId, StatutBien statut);
    
    // Recherche multicritères
    @Query("SELECT b FROM Bien b WHERE " +
           "(:type IS NULL OR b.typeBien = :type) AND " +
           "(:ville IS NULL OR LOWER(b.ville) LIKE LOWER(CONCAT('%', :ville, '%'))) AND " +
           "(:statut IS NULL OR b.statut = :statut) AND " +
           "(:prixMin IS NULL OR b.prixVente >= :prixMin) AND " +
           "(:prixMax IS NULL OR b.prixVente <= :prixMax)")
    List<Bien> searchBiens(
            @Param("type") TypeBien type,
            @Param("ville") String ville,
            @Param("statut") StatutBien statut,
            @Param("prixMin") Double prixMin,
            @Param("prixMax") Double prixMax
    );
}