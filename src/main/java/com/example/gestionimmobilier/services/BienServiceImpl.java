package com.example.gestionimmobilier.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.BienRequestDTO;
import com.example.gestionimmobilier.dtos.BienResponseDTO;
import com.example.gestionimmobilier.dtos.BienSearchDTO;
import com.example.gestionimmobilier.entities.Bien;
import com.example.gestionimmobilier.entities.Client;
import com.example.gestionimmobilier.entities.HistoriqueStatutBien;
import com.example.gestionimmobilier.entities.Role;
import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.TypeBien;
import com.example.gestionimmobilier.entities.Utilisateur;
import com.example.gestionimmobilier.exception.BusinessException;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.BienRepository;
import com.example.gestionimmobilier.repositories.ClientRepository;
import com.example.gestionimmobilier.repositories.HistoriqueStatutBienRepository;
import com.example.gestionimmobilier.repositories.LocationRepository;
import com.example.gestionimmobilier.repositories.UtilisateurRepository;
import com.example.gestionimmobilier.repositories.VenteRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BienServiceImpl implements BienService {
    
    private final BienRepository bienRepository;
    private final ClientRepository clientRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final VenteRepository venteRepository;
    private final LocationRepository locationRepository;
    private final HistoriqueStatutBienRepository historiqueStatutBienRepository;
    private final NotificationService notificationService;  // ✅ AJOUTÉ

    public BienServiceImpl(BienRepository bienRepository,
                           ClientRepository clientRepository,
                           UtilisateurRepository utilisateurRepository,
                           VenteRepository venteRepository,
                           LocationRepository locationRepository,
                           HistoriqueStatutBienRepository historiqueStatutBienRepository,
                           NotificationService notificationService) {
        this.bienRepository = bienRepository;
        this.clientRepository = clientRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.venteRepository = venteRepository;
        this.locationRepository = locationRepository;
        this.historiqueStatutBienRepository = historiqueStatutBienRepository;
        this.notificationService = notificationService;  // ✅ AJOUTÉ
    }
    
    @Override
    public BienResponseDTO createBien(BienRequestDTO dto) {
        // Vérifier si la référence existe déjà
        if (bienRepository.existsByReference(dto.getReference())) {
            throw new BusinessException("Un bien avec cette référence existe déjà !");
        }
        
        // Vérifier que le propriétaire existe
        Client proprietaire = clientRepository.findById(dto.getProprietaireId())
            .orElseThrow(() -> new ResourceNotFoundException("Propriétaire non trouvé avec l'ID: " + dto.getProprietaireId()));
        
        // Vérifier que l'agent existe
        Utilisateur agent = utilisateurRepository.findById(dto.getAgentId())
            .orElseThrow(() -> new ResourceNotFoundException("Agent non trouvé avec l'ID: " + dto.getAgentId()));
        
        // Vérifier que l'agent a le rôle AGENT
        if (agent.getRole() != Role.AGENT) {
            throw new BusinessException("L'utilisateur sélectionné n'est pas un agent !");
        }
        
        // Valider les règles métier
        validateBienRules(dto);
        
        Bien bien = new Bien();
        bien.setReference(dto.getReference());
        bien.setTypeBien(dto.getTypeBien());
        bien.setSurfaceM2(dto.getSurfaceM2());
        bien.setNombrePieces(dto.getNombrePieces());
        bien.setAdresse(dto.getAdresse());
        bien.setCodePostal(dto.getCodePostal());
        bien.setVille(dto.getVille());
        bien.setDpe(dto.getDpe());
        bien.setPrixVente(dto.getPrixVente());
        bien.setLoyerMensuel(dto.getLoyerMensuel());
        bien.setStatut(StatutBien.DISPONIBLE);
        bien.setProprietaire(proprietaire);
        bien.setAgent(agent);
        bien.setDateCreation(LocalDateTime.now());
        
        Bien savedBien = bienRepository.save(bien);
        
        // Enregistrer dans l'historique
        enregistrerHistorique(savedBien, null, StatutBien.DISPONIBLE.name(), agent.getId());
        
        return mapToResponseDTO(savedBien);
    }
    
    @Override
    public BienResponseDTO updateBien(Long id, BienRequestDTO dto) {
        Bien bien = bienRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bien non trouvé avec l'ID: " + id));
        
        // Vérifier que le bien n'est pas vendu ou loué
        if (bien.getStatut() == StatutBien.VENDU) {
            throw new BusinessException("Impossible de modifier un bien déjà vendu !");
        }
        if (bien.getStatut() == StatutBien.LOUE) {
            throw new BusinessException("Impossible de modifier un bien déjà loué !");
        }
        
        // Vérifier la référence
        if (dto.getReference() != null && !dto.getReference().equals(bien.getReference())) {
            if (bienRepository.existsByReference(dto.getReference())) {
                throw new BusinessException("Un bien avec cette référence existe déjà !");
            }
            bien.setReference(dto.getReference());
        }
        
        // Mettre à jour les champs
        if (dto.getTypeBien() != null) bien.setTypeBien(dto.getTypeBien());
        if (dto.getSurfaceM2() != null) bien.setSurfaceM2(dto.getSurfaceM2());
        if (dto.getNombrePieces() != null) bien.setNombrePieces(dto.getNombrePieces());
        if (dto.getAdresse() != null) bien.setAdresse(dto.getAdresse());
        if (dto.getCodePostal() != null) bien.setCodePostal(dto.getCodePostal());
        if (dto.getVille() != null) bien.setVille(dto.getVille());
        if (dto.getDpe() != null) bien.setDpe(dto.getDpe());
        if (dto.getPrixVente() != null) bien.setPrixVente(dto.getPrixVente());
        if (dto.getLoyerMensuel() != null) bien.setLoyerMensuel(dto.getLoyerMensuel());
        
        if (dto.getProprietaireId() != null) {
            Client proprietaire = clientRepository.findById(dto.getProprietaireId())
                .orElseThrow(() -> new ResourceNotFoundException("Propriétaire non trouvé"));
            bien.setProprietaire(proprietaire);
        }
        
        if (dto.getAgentId() != null) {
            Utilisateur agent = utilisateurRepository.findById(dto.getAgentId())
                .orElseThrow(() -> new ResourceNotFoundException("Agent non trouvé"));
            bien.setAgent(agent);
        }
        
        // Valider les règles métier après mise à jour
        validateBienRules(dto);
        
        return mapToResponseDTO(bienRepository.save(bien));
    }
    
    @Override
    public void deleteBien(Long id) {
        Bien bien = bienRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bien non trouvé avec l'ID: " + id));
        
        // Vérifier que le bien n'a pas de transactions en cours
        if (bien.getStatut() == StatutBien.VENDU) {
            throw new BusinessException("Impossible de supprimer un bien déjà vendu !");
        }
        if (bien.getStatut() == StatutBien.LOUE) {
            throw new BusinessException("Impossible de supprimer un bien déjà loué !");
        }
        if (bien.getStatut() == StatutBien.EN_OFFRE) {
            throw new BusinessException("Impossible de supprimer un bien en cours d'offre !");
        }
        
        // Vérifier qu'il n'y a pas de vente en cours
        if (venteRepository.existsByBienId(id)) {
            throw new BusinessException("Impossible de supprimer un bien avec une vente en cours !");
        }
        
        // Vérifier qu'il n'y a pas de location en cours
        if (locationRepository.existsByBienId(id)) {
            throw new BusinessException("Impossible de supprimer un bien avec une location en cours !");
        }
        
        bienRepository.delete(bien);
    }
    
    @Override
    public BienResponseDTO getBienById(Long id) {
        Bien bien = bienRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bien non trouvé avec l'ID: " + id));
        return mapToResponseDTO(bien);
    }
    
    @Override
    public BienResponseDTO getBienByReference(String reference) {
        Bien bien = bienRepository.findByReference(reference)
            .orElseThrow(() -> new ResourceNotFoundException("Bien non trouvé avec la référence: " + reference));
        return mapToResponseDTO(bien);
    }
    
    @Override
    public List<BienResponseDTO> getAllBiens() {
        return bienRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<BienResponseDTO> getBiensByStatut(StatutBien statut) {
        return bienRepository.findByStatut(statut).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<BienResponseDTO> getBiensByType(TypeBien typeBien) {
        return bienRepository.findByTypeBien(typeBien).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<BienResponseDTO> getBiensByAgent(Long agentId) {
        return bienRepository.findByAgentId(agentId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<BienResponseDTO> getBiensByProprietaire(Long proprietaireId) {
        return bienRepository.findByProprietaireId(proprietaireId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<BienResponseDTO> getBiensDisponibles() {
        return bienRepository.findBiensDisponibles().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<BienResponseDTO> getBiensAVendre() {
        return bienRepository.findBiensAVendre().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<BienResponseDTO> getBiensALouer() {
        return bienRepository.findBiensALouer().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<BienResponseDTO> searchBiens(BienSearchDTO searchDTO) {
        return bienRepository.searchBiens(
            searchDTO.getTypeBien(),
            searchDTO.getVille(),
            searchDTO.getStatut(),
            searchDTO.getPrixMin(),
            searchDTO.getPrixMax()
        ).stream()
        .map(this::mapToResponseDTO)
        .collect(Collectors.toList());
    }
    
    @Override
    public BienResponseDTO changerStatut(Long id, StatutBien nouveauStatut, Long utilisateurId) {
        Bien bien = bienRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bien non trouvé avec l'ID: " + id));
        
        // Vérifier les transitions autorisées
        if (bien.getStatut() == StatutBien.VENDU && nouveauStatut != StatutBien.VENDU) {
            throw new BusinessException("Un bien vendu ne peut pas changer de statut !");
        }
        if (bien.getStatut() == StatutBien.LOUE && nouveauStatut != StatutBien.LOUE) {
            throw new BusinessException("Un bien loué ne peut pas changer de statut !");
        }
        
        String ancienStatut = bien.getStatut().name();
        bien.setStatut(nouveauStatut);
        Bien updatedBien = bienRepository.save(bien);
        
        // Enregistrer dans l'historique
        enregistrerHistorique(updatedBien, ancienStatut, nouveauStatut.name(), utilisateurId);
        
        return mapToResponseDTO(updatedBien);
    }
    
    @Override
    public long countByStatut(StatutBien statut) {
        return bienRepository.countByStatut(statut);
    }
    
    @Override
    public long countByType(TypeBien typeBien) {
        return bienRepository.countByTypeBien(typeBien);
    }
    
    // =============================================
    // MÉTHODES PRIVÉES
    // =============================================
    
    private void validateBienRules(BienRequestDTO dto) {
        // Un bien ne peut pas être à la fois vendu ET loué
        if (dto.getPrixVente() != null && dto.getLoyerMensuel() != null) {
            throw new BusinessException("Un bien ne peut pas être à la fois en vente et en location !");
        }
        
        // Si le bien est en vente, il doit avoir un prix
        if (dto.getPrixVente() != null && dto.getPrixVente() <= 0) {
            throw new BusinessException("Le prix de vente doit être positif !");
        }
        
        // Si le bien est en location, il doit avoir un loyer
        if (dto.getLoyerMensuel() != null && dto.getLoyerMensuel() <= 0) {
            throw new BusinessException("Le loyer mensuel doit être positif !");
        }
    }
    
    private void enregistrerHistorique(Bien bien, String ancienStatut, String nouveauStatut, Long utilisateurId) {
        Utilisateur utilisateur = utilisateurRepository.findById(utilisateurId)
            .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'ID: " + utilisateurId));
        
        HistoriqueStatutBien historique = new HistoriqueStatutBien();
        historique.setBien(bien);
        historique.setAncienStatut(ancienStatut);
        historique.setNouveauStatut(nouveauStatut);
        historique.setUtilisateur(utilisateur);
        historique.setDateChangement(LocalDateTime.now());
        
        historiqueStatutBienRepository.save(historique);
    }
    
    private BienResponseDTO mapToResponseDTO(Bien bien) {
        BienResponseDTO dto = new BienResponseDTO();
        dto.setId(bien.getId());
        dto.setReference(bien.getReference());
        dto.setTypeBien(bien.getTypeBien());
        dto.setSurfaceM2(bien.getSurfaceM2());
        dto.setNombrePieces(bien.getNombrePieces());
        dto.setAdresse(bien.getAdresse());
        dto.setCodePostal(bien.getCodePostal());
        dto.setVille(bien.getVille());
        dto.setDpe(bien.getDpe());
        dto.setPrixVente(bien.getPrixVente());
        dto.setLoyerMensuel(bien.getLoyerMensuel());
        dto.setStatut(bien.getStatut());
        
        if (bien.getProprietaire() != null) {
            dto.setProprietaireId(bien.getProprietaire().getId());
            dto.setProprietaireNom(bien.getProprietaire().getNom() + " " + bien.getProprietaire().getPrenom());
        }
        
        if (bien.getAgent() != null) {
            dto.setAgentId(bien.getAgent().getId());
            dto.setAgentNom(bien.getAgent().getNom());
        }
        
        dto.setDateCreation(bien.getDateCreation());
        return dto;
    }
}