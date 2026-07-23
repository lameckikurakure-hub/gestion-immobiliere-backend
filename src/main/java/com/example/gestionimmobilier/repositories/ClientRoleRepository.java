package com.example.gestionimmobilier.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.entities.ClientRole;

import java.util.List;

@Repository
public interface ClientRoleRepository extends JpaRepository<ClientRole, Long> {
    
    // Trouver les rôles d'un client
    List<ClientRole> findByClientId(Long clientId);
    
    // Supprimer tous les rôles d'un client
    @Modifying
    @Transactional
    @Query("DELETE FROM ClientRole cr WHERE cr.client.id = :clientId")
    void deleteByClientId(@Param("clientId") Long clientId);
    
    // Vérifier si un client a un rôle spécifique
    boolean existsByClientIdAndRole(Long clientId, String role);
    
    // Trouver les clients avec un rôle spécifique
    @Query("SELECT cr.client.id FROM ClientRole cr WHERE cr.role = :role")
    List<Long> findClientIdsByRole(@Param("role") String role);
}