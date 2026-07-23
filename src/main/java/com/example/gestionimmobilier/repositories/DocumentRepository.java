package com.example.gestionimmobilier.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.entities.Document;
import com.example.gestionimmobilier.entities.TypeDocument;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    
    // Trouver les documents par type
    List<Document> findByTypeDocument(TypeDocument typeDocument);
    
    // Trouver les documents d'un bien
    List<Document> findByBienId(Long bienId);
    
    // Trouver les documents d'une vente
    List<Document> findByVenteId(Long venteId);
    
    // Trouver les documents d'une location
    List<Document> findByLocationId(Long locationId);
    
    // Trouver les documents par nom (recherche partielle)
    List<Document> findByNomContainingIgnoreCase(String nom);
    
    // Supprimer tous les documents d'un bien
    @Modifying
    @Transactional
    @Query("DELETE FROM Document d WHERE d.bien.id = :bienId")
    void deleteByBienId(@Param("bienId") Long bienId);
    
    // Supprimer tous les documents d'une vente
    @Modifying
    @Transactional
    @Query("DELETE FROM Document d WHERE d.vente.id = :venteId")
    void deleteByVenteId(@Param("venteId") Long venteId);
    
    // Supprimer tous les documents d'une location
    @Modifying
    @Transactional
    @Query("DELETE FROM Document d WHERE d.location.id = :locationId")
    void deleteByLocationId(@Param("locationId") Long locationId);
    
    // Compter les documents par type
    long countByTypeDocument(TypeDocument typeDocument);
}