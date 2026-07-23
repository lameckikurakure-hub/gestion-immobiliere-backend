package com.example.gestionimmobilier.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.gestionimmobilier.entities.Client;
import com.example.gestionimmobilier.entities.TypeClient;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    
    // Trouver un client par email
    Optional<Client> findByEmail(String email);
    
    // Vérifier si un email existe déjà
    boolean existsByEmail(String email);
    
    // Trouver les clients par type (PARTICULIER ou SOCIETE)
    List<Client> findByTypeClient(TypeClient typeClient);
    
    // Recherche par nom ou prénom (recherche partielle)
    List<Client> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);
    
    // Trouver un client par téléphone
    Optional<Client> findByTelephone(String telephone);
    
    // Compter les clients par type
    long countByTypeClient(TypeClient typeClient);
    
    // Trouver les clients qui ont un rôle spécifique sur un bien
    @Query("SELECT DISTINCT c FROM Client c JOIN ClientRole cr ON c.id = cr.client.id WHERE cr.role = :role")
    List<Client> findClientsByRole(@Param("role") String role);
    
    // Trouver les clients qui n'ont pas de transactions actives (pour suppression)
    @Query("SELECT c FROM Client c WHERE c.id NOT IN (" +
           "SELECT DISTINCT v.acquereur.id FROM Vente v WHERE v.statut IN ('OFFRE', 'COMPROMIS')" +
           "UNION " +
           "SELECT DISTINCT l.locataire.id FROM Location l WHERE l.statut = 'ACTIF'" +
           "UNION " +
           "SELECT DISTINCT l.bailleur.id FROM Location l WHERE l.statut = 'ACTIF'" +
           ")")
    List<Client> findClientsWithoutActiveTransactions();
}