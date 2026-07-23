package com.example.gestionimmobilier.services;

import java.time.LocalDate;
import java.util.List;

import com.example.gestionimmobilier.dtos.EcheancierRequestDTO;
import com.example.gestionimmobilier.dtos.EcheancierResponseDTO;

public interface EcheancierLocationService {
    
    EcheancierResponseDTO createEcheance(EcheancierRequestDTO dto);
    EcheancierResponseDTO updateEcheance(Long id, EcheancierRequestDTO dto);
    void deleteEcheance(Long id);
    EcheancierResponseDTO getEcheanceById(Long id);
    List<EcheancierResponseDTO> getEcheancesByLocation(Long locationId);
    List<EcheancierResponseDTO> getImpayesByLocation(Long locationId);
    List<EcheancierResponseDTO> getAllImpayes();
    EcheancierResponseDTO marquerPayee(Long id, LocalDate datePaiement);
    long countImpayesByLocation(Long locationId);
    Double totalImpayesByLocation(Long locationId);
}