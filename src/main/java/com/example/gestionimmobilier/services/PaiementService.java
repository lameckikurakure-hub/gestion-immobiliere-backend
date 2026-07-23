package com.example.gestionimmobilier.services;


import java.time.LocalDate;
import java.util.List;

import com.example.gestionimmobilier.dtos.PaiementRequestDTO;
import com.example.gestionimmobilier.dtos.PaiementResponseDTO;

public interface PaiementService {
    
    PaiementResponseDTO createPaiement(PaiementRequestDTO dto);
    PaiementResponseDTO updatePaiement(Long id, PaiementRequestDTO dto);
    void deletePaiement(Long id);
    PaiementResponseDTO getPaiementById(Long id);
    List<PaiementResponseDTO> getAllPaiements();
    List<PaiementResponseDTO> getPaiementsByVente(Long venteId);
    List<PaiementResponseDTO> getPaiementsByLocation(Long locationId);
    List<PaiementResponseDTO> getPaiementsBetweenDates(LocalDate debut, LocalDate fin);
    List<PaiementResponseDTO> getPaiementsDuJour();
    List<PaiementResponseDTO> getPaiementsDuMois();
    Double sumByVente(Long venteId);
    Double sumByLocation(Long locationId);
}