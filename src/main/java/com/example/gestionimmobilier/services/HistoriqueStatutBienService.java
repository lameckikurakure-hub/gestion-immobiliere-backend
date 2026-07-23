package com.example.gestionimmobilier.services;


import java.time.LocalDateTime;
import java.util.List;

import com.example.gestionimmobilier.dtos.HistoriqueStatutRequestDTO;
import com.example.gestionimmobilier.dtos.HistoriqueStatutResponseDTO;

public interface HistoriqueStatutBienService {
    
    HistoriqueStatutResponseDTO enregistrerChangement(HistoriqueStatutRequestDTO dto);
    List<HistoriqueStatutResponseDTO> getHistoriqueByBien(Long bienId);
    HistoriqueStatutResponseDTO getDernierStatutByBien(Long bienId);
    List<HistoriqueStatutResponseDTO> getHistoriqueByUtilisateur(Long utilisateurId);
    List<HistoriqueStatutResponseDTO> getHistoriqueBetweenDates(LocalDateTime debut, LocalDateTime fin);
    long countChangementsByBien(Long bienId);
}