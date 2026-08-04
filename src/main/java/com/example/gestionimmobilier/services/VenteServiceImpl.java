package com.example.gestionimmobilier.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.VenteRequestDTO;
import com.example.gestionimmobilier.dtos.VenteResponseDTO;
import com.example.gestionimmobilier.entities.Bien;
import com.example.gestionimmobilier.entities.Client;
import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.StatutVente;
import com.example.gestionimmobilier.entities.Vente;
import com.example.gestionimmobilier.exception.BusinessException;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.BienRepository;
import com.example.gestionimmobilier.repositories.ClientRepository;
import com.example.gestionimmobilier.repositories.HistoriqueStatutBienRepository;
import com.example.gestionimmobilier.repositories.UtilisateurRepository;
import com.example.gestionimmobilier.repositories.VenteRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class VenteServiceImpl implements VenteService {
    
    private final VenteRepository venteRepository;
    private final BienRepository bienRepository;
    private final ClientRepository clientRepository;
    private final HistoriqueStatutBienRepository historiqueStatutBienRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final NotificationService notificationService;  // ✅ AJOUTÉ

    // ✅ CONSTRUCTEUR CORRIGÉ
    public VenteServiceImpl(VenteRepository venteRepository,
                            BienRepository bienRepository,
                            ClientRepository clientRepository,
                            HistoriqueStatutBienRepository historiqueStatutBienRepository,
                            UtilisateurRepository utilisateurRepository,
                            NotificationService notificationService) {  // ✅ L'accolade est ICI
        this.venteRepository = venteRepository;
        this.bienRepository = bienRepository;
        this.clientRepository = clientRepository;
        this.historiqueStatutBienRepository = historiqueStatutBienRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.notificationService = notificationService;
    }
    
    @Override
    public VenteResponseDTO createVente(VenteRequestDTO dto) {
        // 1. Vérifier que le bien existe
        Bien bien = bienRepository.findById(dto.getBienId())
            .orElseThrow(() -> new ResourceNotFoundException("Bien non trouvé avec l'ID: " + dto.getBienId()));
        
        // 2. Vérifier que le bien est disponible
        if (bien.getStatut() == StatutBien.VENDU) {
            throw new BusinessException("Ce bien est déjà vendu !");
        }
        if (bien.getStatut() == StatutBien.LOUE) {
            throw new BusinessException("Ce bien est déjà loué !");
        }
        if (venteRepository.existsByBienId(bien.getId())) {
            throw new BusinessException("Une vente est déjà en cours pour ce bien !");
        }
        
        // 3. Vérifier que l'acquéreur existe
        Client acquereur = clientRepository.findById(dto.getAcquereurId())
            .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'ID: " + dto.getAcquereurId()));
        
        // 4. Créer la vente
        Vente vente = new Vente();
        vente.setBien(bien);
        vente.setAcquereur(acquereur);
        vente.setPrixFinal(dto.getPrixFinal());
        vente.setCommission(dto.getCommission() != null ? dto.getCommission() : 0.0);
        vente.setStatut(dto.getStatut() != null ? dto.getStatut() : StatutVente.OFFRE);
        vente.setDateOffre(LocalDateTime.now());
        vente.setDateCompromis(dto.getDateCompromis());
        vente.setDateActe(dto.getDateActe());
        
        // 5. Sauvegarder
        Vente savedVente = venteRepository.save(vente);
        
        // 6. Mettre à jour le statut du bien
        bien.setStatut(StatutBien.EN_OFFRE);
        bienRepository.save(bien);
        
        // ✅ NOTIFICATION : Offre créée
        notificationService.notifyOffreAcceptee(savedVente);
        
        return mapToResponseDTO(savedVente);
    }
    
    @Override
    public VenteResponseDTO updateVente(Long id, VenteRequestDTO dto) {
        Vente vente = venteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Vente non trouvée avec l'ID: " + id));
        
        if (vente.getStatut() == StatutVente.ACTE) {
            throw new BusinessException("Impossible de modifier une vente finalisée !");
        }
        
        if (dto.getAcquereurId() != null) {
            Client acquereur = clientRepository.findById(dto.getAcquereurId())
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé"));
            vente.setAcquereur(acquereur);
        }
        
        if (dto.getPrixFinal() != null) {
            vente.setPrixFinal(dto.getPrixFinal());
        }
        
        if (dto.getCommission() != null) {
            vente.setCommission(dto.getCommission());
        }
        
        if (dto.getDateCompromis() != null) {
            vente.setDateCompromis(dto.getDateCompromis());
        }
        
        if (dto.getDateActe() != null) {
            vente.setDateActe(dto.getDateActe());
        }
        
        Vente updatedVente = venteRepository.save(vente);
        return mapToResponseDTO(updatedVente);
    }
    
    @Override
    public VenteResponseDTO updateStatut(Long id, StatutVente nouveauStatut) {
        Vente vente = venteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Vente non trouvée avec l'ID: " + id));
        
        // Vérifier les transitions autorisées
        if (vente.getStatut() == StatutVente.ACTE && nouveauStatut != StatutVente.ACTE) {
            throw new BusinessException("Une vente finalisée ne peut pas changer de statut !");
        }
        
        vente.setStatut(nouveauStatut);
        
        // Si passage à COMPROMIS
        if (nouveauStatut == StatutVente.COMPROMIS) {
            vente.setDateCompromis(LocalDate.now());
        }
        
        // Si passage à ACTE (vente finalisée)
        if (nouveauStatut == StatutVente.ACTE) {
            vente.setDateActe(LocalDate.now());
            // Mettre à jour le statut du bien
            Bien bien = vente.getBien();
            bien.setStatut(StatutBien.VENDU);
            bienRepository.save(bien);
            
            // ✅ NOTIFICATION : Bien vendu
            notificationService.notifyBienVendu(bien, vente);
        }
        
        Vente updatedVente = venteRepository.save(vente);
        return mapToResponseDTO(updatedVente);
    }
    
    @Override
    public void deleteVente(Long id) {
        Vente vente = venteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Vente non trouvée avec l'ID: " + id));
        
        // Vérifier que la vente n'est pas finalisée
        if (vente.getStatut() == StatutVente.ACTE) {
            throw new BusinessException("Impossible de supprimer une vente finalisée !");
        }
        
        // Remettre le bien disponible
        Bien bien = vente.getBien();
        bien.setStatut(StatutBien.DISPONIBLE);
        bienRepository.save(bien);
        
        venteRepository.delete(vente);
    }
    
    @Override
    public VenteResponseDTO getVenteById(Long id) {
        Vente vente = venteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Vente non trouvée avec l'ID: " + id));
        return mapToResponseDTO(vente);
    }
    
    @Override
    public List<VenteResponseDTO> getAllVentes() {
        return venteRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<VenteResponseDTO> getVentesByStatut(StatutVente statut) {
        return venteRepository.findByStatut(statut).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<VenteResponseDTO> getVentesByAcquereur(Long acquereurId) {
        return venteRepository.findByAcquereurId(acquereurId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<VenteResponseDTO> getVentesDuMois() {
        return venteRepository.findVentesDuMois().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<VenteResponseDTO> getVentesFinalisees() {
        return venteRepository.findVentesFinalisees().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public long countByStatut(StatutVente statut) {
        return venteRepository.countByStatut(statut);
    }
    
    @Override
    public long countVentesFinaliseesDuMois() {
        return venteRepository.countVentesFinaliseesDuMois();
    }
    
    @Override
    public boolean isBienDisponible(Long bienId) {
        return !venteRepository.existsByBienId(bienId);
    }
    
    @Override
    public boolean existsByBienId(Long bienId) {
        return venteRepository.existsByBienId(bienId);
    }
    
    // =============================================
    // MÉTHODE DE MAPPING
    // =============================================
    
    private VenteResponseDTO mapToResponseDTO(Vente vente) {
        VenteResponseDTO dto = new VenteResponseDTO();
        dto.setId(vente.getId());
        
        if (vente.getBien() != null) {
            dto.setBienId(vente.getBien().getId());
            dto.setBienReference(vente.getBien().getReference());
            dto.setBienAdresse(vente.getBien().getAdresse() + ", " + 
                               vente.getBien().getCodePostal() + " " + 
                               vente.getBien().getVille());
        }
        
        if (vente.getAcquereur() != null) {
            dto.setAcquereurId(vente.getAcquereur().getId());
            dto.setAcquereurNom(vente.getAcquereur().getNom());
            dto.setAcquereurPrenom(vente.getAcquereur().getPrenom());
        }
        
        dto.setPrixFinal(vente.getPrixFinal());
        dto.setCommission(vente.getCommission());
        dto.setStatut(vente.getStatut());
        dto.setDateOffre(vente.getDateOffre());
        dto.setDateCompromis(vente.getDateCompromis());
        dto.setDateActe(vente.getDateActe());
        
        return dto;
    }
}