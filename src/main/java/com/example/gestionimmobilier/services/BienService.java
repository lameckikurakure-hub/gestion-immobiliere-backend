package com.example.gestionimmobilier.services;

import java.util.List;

import com.example.gestionimmobilier.dtos.BienRequestDTO;
import com.example.gestionimmobilier.dtos.BienResponseDTO;
import com.example.gestionimmobilier.dtos.BienSearchDTO;
import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.TypeBien;

public interface BienService {
    
    BienResponseDTO createBien(BienRequestDTO dto);
    BienResponseDTO updateBien(Long id, BienRequestDTO dto);
    void deleteBien(Long id);
    BienResponseDTO getBienById(Long id);
    BienResponseDTO getBienByReference(String reference);
    List<BienResponseDTO> getAllBiens();
    List<BienResponseDTO> getBiensByStatut(StatutBien statut);
    List<BienResponseDTO> getBiensByType(TypeBien typeBien);
    List<BienResponseDTO> getBiensByAgent(Long agentId);
    List<BienResponseDTO> getBiensByProprietaire(Long proprietaireId);
    List<BienResponseDTO> getBiensDisponibles();
    List<BienResponseDTO> getBiensAVendre();
    List<BienResponseDTO> getBiensALouer();
    List<BienResponseDTO> searchBiens(BienSearchDTO searchDTO);
    BienResponseDTO changerStatut(Long id, StatutBien nouveauStatut, Long utilisateurId);
    long countByStatut(StatutBien statut);
    long countByType(TypeBien typeBien);
}