package com.example.gestionimmobilier.services;


import java.util.List;

import com.example.gestionimmobilier.dtos.VenteRequestDTO;
import com.example.gestionimmobilier.dtos.VenteResponseDTO;
import com.example.gestionimmobilier.entities.StatutVente;

public interface VenteService {
    
    VenteResponseDTO createVente(VenteRequestDTO dto);
    VenteResponseDTO updateVente(Long id, VenteRequestDTO dto);
    VenteResponseDTO updateStatut(Long id, StatutVente nouveauStatut);
    void deleteVente(Long id);
    VenteResponseDTO getVenteById(Long id);
    List<VenteResponseDTO> getAllVentes();
    List<VenteResponseDTO> getVentesByStatut(StatutVente statut);
    List<VenteResponseDTO> getVentesByAcquereur(Long acquereurId);
    List<VenteResponseDTO> getVentesDuMois();
    List<VenteResponseDTO> getVentesFinalisees();
    long countByStatut(StatutVente statut);
    long countVentesFinaliseesDuMois();
    boolean isBienDisponible(Long bienId);
    boolean existsByBienId(Long bienId);
}