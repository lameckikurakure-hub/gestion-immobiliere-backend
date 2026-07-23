package com.example.gestionimmobilier.services;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.HistoriqueStatutRequestDTO;
import com.example.gestionimmobilier.dtos.HistoriqueStatutResponseDTO;
import com.example.gestionimmobilier.entities.Bien;
import com.example.gestionimmobilier.entities.HistoriqueStatutBien;
import com.example.gestionimmobilier.entities.Utilisateur;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.BienRepository;
import com.example.gestionimmobilier.repositories.HistoriqueStatutBienRepository;
import com.example.gestionimmobilier.repositories.UtilisateurRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class HistoriqueStatutBienServiceImpl implements HistoriqueStatutBienService {
    
    private final HistoriqueStatutBienRepository historiqueStatutBienRepository;
    private final BienRepository bienRepository;
    private final UtilisateurRepository utilisateurRepository;
    
    public HistoriqueStatutBienServiceImpl(HistoriqueStatutBienRepository historiqueStatutBienRepository,
                                           BienRepository bienRepository,
                                           UtilisateurRepository utilisateurRepository) {
        this.historiqueStatutBienRepository = historiqueStatutBienRepository;
        this.bienRepository = bienRepository;
        this.utilisateurRepository = utilisateurRepository;
    }
    
    @Override
    public HistoriqueStatutResponseDTO enregistrerChangement(HistoriqueStatutRequestDTO dto) {
        Bien bien = bienRepository.findById(dto.getBienId())
            .orElseThrow(() -> new ResourceNotFoundException("Bien non trouvé avec l'ID: " + dto.getBienId()));
        
        Utilisateur utilisateur = utilisateurRepository.findById(dto.getUtilisateurId())
            .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'ID: " + dto.getUtilisateurId()));
        
        HistoriqueStatutBien historique = new HistoriqueStatutBien();
        historique.setBien(bien);
        historique.setAncienStatut(dto.getAncienStatut());
        historique.setNouveauStatut(dto.getNouveauStatut());
        historique.setUtilisateur(utilisateur);
        historique.setDateChangement(LocalDateTime.now());
        
        HistoriqueStatutBien savedHistorique = historiqueStatutBienRepository.save(historique);
        return mapToResponseDTO(savedHistorique);
    }
    
    @Override
    public List<HistoriqueStatutResponseDTO> getHistoriqueByBien(Long bienId) {
        return historiqueStatutBienRepository.findByBienIdOrderByDateChangementDesc(bienId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public HistoriqueStatutResponseDTO getDernierStatutByBien(Long bienId) {
        HistoriqueStatutBien historique = historiqueStatutBienRepository.findDernierStatutByBienId(bienId);
        if (historique == null) {
            throw new ResourceNotFoundException("Aucun historique trouvé pour ce bien !");
        }
        return mapToResponseDTO(historique);
    }
    
    @Override
    public List<HistoriqueStatutResponseDTO> getHistoriqueByUtilisateur(Long utilisateurId) {
        return historiqueStatutBienRepository.findByUtilisateurId(utilisateurId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<HistoriqueStatutResponseDTO> getHistoriqueBetweenDates(LocalDateTime debut, LocalDateTime fin) {
        return historiqueStatutBienRepository.findByBienIdAndDateChangementBetween(null, debut, fin).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public long countChangementsByBien(Long bienId) {
        return historiqueStatutBienRepository.countByBienId(bienId);
    }
    
    // =============================================
    // MÉTHODE DE MAPPING
    // =============================================
    
    private HistoriqueStatutResponseDTO mapToResponseDTO(HistoriqueStatutBien historique) {
        HistoriqueStatutResponseDTO dto = new HistoriqueStatutResponseDTO();
        dto.setId(historique.getId());
        
        if (historique.getBien() != null) {
            dto.setBienId(historique.getBien().getId());
            dto.setBienReference(historique.getBien().getReference());
        }
        
        dto.setAncienStatut(historique.getAncienStatut());
        dto.setNouveauStatut(historique.getNouveauStatut());
        dto.setDateChangement(historique.getDateChangement());
        
        if (historique.getUtilisateur() != null) {
            dto.setUtilisateurNom(historique.getUtilisateur().getNom());
            dto.setUtilisateurEmail(historique.getUtilisateur().getEmail());
        }
        
        return dto;
    }
}