package com.example.gestionimmobilier.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.PaiementRequestDTO;
import com.example.gestionimmobilier.dtos.PaiementResponseDTO;
import com.example.gestionimmobilier.entities.EcheancierLocation;
import com.example.gestionimmobilier.entities.Location;  // ✅ BON IMPORT
import com.example.gestionimmobilier.entities.Paiement;
import com.example.gestionimmobilier.entities.Vente;
import com.example.gestionimmobilier.exception.BusinessException;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.EcheancierLocationRepository;
import com.example.gestionimmobilier.repositories.LocationRepository;
import com.example.gestionimmobilier.repositories.PaiementRepository;
import com.example.gestionimmobilier.repositories.VenteRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaiementServiceImpl implements PaiementService {
    
    private final PaiementRepository paiementRepository;
    private final VenteRepository venteRepository;
    private final LocationRepository locationRepository;
    private final EcheancierLocationRepository echeancierLocationRepository;
    private final NotificationService notificationService;  // ✅ AJOUTÉ

    public PaiementServiceImpl(PaiementRepository paiementRepository,
                               VenteRepository venteRepository,
                               LocationRepository locationRepository,
                               EcheancierLocationRepository echeancierLocationRepository,
                               NotificationService notificationService) {  // ✅ AJOUTÉ
        this.paiementRepository = paiementRepository;
        this.venteRepository = venteRepository;
        this.locationRepository = locationRepository;
        this.echeancierLocationRepository = echeancierLocationRepository;
        this.notificationService = notificationService;
    }
    
    @Override
    public PaiementResponseDTO createPaiement(PaiementRequestDTO dto) {
        // Vérifier qu'un paiement référence soit une vente, soit une location (exclusif)
        if (dto.getReferenceVenteId() == null && dto.getReferenceLocationId() == null) {
            throw new BusinessException("Un paiement doit référencer une vente ou une location !");
        }
        
        if (dto.getReferenceVenteId() != null && dto.getReferenceLocationId() != null) {
            throw new BusinessException("Un paiement ne peut pas référencer à la fois une vente et une location !");
        }
        
        Paiement paiement = new Paiement();
        paiement.setMontant(dto.getMontant());
        paiement.setDatePaiement(dto.getDatePaiement());
        paiement.setModePaiement(dto.getModePaiement());
        paiement.setCommentaire(dto.getCommentaire());
        
        // Si paiement de vente
        if (dto.getReferenceVenteId() != null) {
            Vente vente = venteRepository.findById(dto.getReferenceVenteId())
                .orElseThrow(() -> new ResourceNotFoundException("Vente non trouvée avec l'ID: " + dto.getReferenceVenteId()));
            paiement.setReferenceVente(vente);
        }
        
        // Si paiement de location
        if (dto.getReferenceLocationId() != null) {
            Location location = locationRepository.findById(dto.getReferenceLocationId())
                .orElseThrow(() -> new ResourceNotFoundException("Location non trouvée avec l'ID: " + dto.getReferenceLocationId()));
            
            paiement.setReferenceLocation(location);

            // Marquer l'échéance comme payée (pour le mois en cours)
            marquerEcheancePayee(location.getId(), dto.getDatePaiement());
        }
        
        Paiement savedPaiement = paiementRepository.save(paiement);
        return mapToResponseDTO(savedPaiement);
    }
    
    @Override
    public PaiementResponseDTO updatePaiement(Long id, PaiementRequestDTO dto) {
        Paiement paiement = paiementRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Paiement non trouvé avec l'ID: " + id));
        
        if (dto.getMontant() != null) {
            paiement.setMontant(dto.getMontant());
        }
        
        if (dto.getDatePaiement() != null) {
            paiement.setDatePaiement(dto.getDatePaiement());
        }
        
        if (dto.getModePaiement() != null) {
            paiement.setModePaiement(dto.getModePaiement());
        }
        
        if (dto.getCommentaire() != null) {
            paiement.setCommentaire(dto.getCommentaire());
        }
        
        Paiement updatedPaiement = paiementRepository.save(paiement);
        return mapToResponseDTO(updatedPaiement);
    }
    
    @Override
    public void deletePaiement(Long id) {
        Paiement paiement = paiementRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Paiement non trouvé avec l'ID: " + id));
        paiementRepository.delete(paiement);
    }
    
    @Override
    public PaiementResponseDTO getPaiementById(Long id) {
        Paiement paiement = paiementRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Paiement non trouvé avec l'ID: " + id));
        return mapToResponseDTO(paiement);
    }
    
    @Override
    public List<PaiementResponseDTO> getAllPaiements() {
        return paiementRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<PaiementResponseDTO> getPaiementsByVente(Long venteId) {
        return paiementRepository.findByReferenceVenteId(venteId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<PaiementResponseDTO> getPaiementsByLocation(Long locationId) {
        return paiementRepository.findByReferenceLocationId(locationId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<PaiementResponseDTO> getPaiementsBetweenDates(LocalDate debut, LocalDate fin) {
        return paiementRepository.findByDatePaiementBetween(debut, fin).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<PaiementResponseDTO> getPaiementsDuJour() {
        return paiementRepository.findPaiementsDuJour().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<PaiementResponseDTO> getPaiementsDuMois() {
        return paiementRepository.findPaiementsDuMois().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public Double sumByVente(Long venteId) {
        return paiementRepository.sumByReferenceVenteId(venteId);
    }
    
    @Override
    public Double sumByLocation(Long locationId) {
        return paiementRepository.sumByReferenceLocationId(locationId);
    }
    
    // =============================================
    // MÉTHODES PRIVÉES
    // =============================================
    
    private void marquerEcheancePayee(Long locationId, LocalDate datePaiement) {
        LocalDate debutMois = LocalDate.now().withDayOfMonth(1);
        LocalDate finMois = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
        
        List<EcheancierLocation> echeances = echeancierLocationRepository.findByLocationIdOrderByMoisAnneeAsc(locationId);
        
        for (EcheancierLocation echeance : echeances) {
            if (!echeance.getPaye() && 
                !echeance.getMoisAnnee().isBefore(debutMois) && 
                !echeance.getMoisAnnee().isAfter(finMois)) {
                echeance.setPaye(true);
                echeance.setDatePaiement(datePaiement);
                echeancierLocationRepository.save(echeance);
                
                // ✅ NOTIFICATION : Loyer payé (optionnel)
                notificationService.notifyLoyerPaye(echeance);
              
                break;
            }
        }
    }
    
    // ✅ mapToResponseDTO CORRIGÉ
    private PaiementResponseDTO mapToResponseDTO(Paiement paiement) {
        PaiementResponseDTO dto = new PaiementResponseDTO();
        dto.setId(paiement.getId());
        dto.setMontant(paiement.getMontant());
        dto.setDatePaiement(paiement.getDatePaiement());
        dto.setModePaiement(paiement.getModePaiement());
        dto.setCommentaire(paiement.getCommentaire());

        if (paiement.getReferenceVente() != null) {
            dto.setVenteId(paiement.getReferenceVente().getId());
            dto.setVenteBienReference(paiement.getReferenceVente().getBien().getReference());
            dto.setTypePaiement("VENTE");
        } else if (paiement.getReferenceLocation() != null) {
            // ✅ CORRECT : on utilise getReferenceLocation()
            dto.setLocationId(paiement.getReferenceLocation().getId());
            dto.setLocationBienReference(paiement.getReferenceLocation().getBien().getReference());
            dto.setLocataireNom(paiement.getReferenceLocation().getLocataire().getNom());
            dto.setTypePaiement("LOCATION");
        }

        return dto;
    }
}