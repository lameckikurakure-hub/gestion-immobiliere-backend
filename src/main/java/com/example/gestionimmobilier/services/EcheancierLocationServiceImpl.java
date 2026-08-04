package com.example.gestionimmobilier.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.EcheancierRequestDTO;
import com.example.gestionimmobilier.dtos.EcheancierResponseDTO;
import com.example.gestionimmobilier.entities.Bien;
import com.example.gestionimmobilier.entities.Client;
import com.example.gestionimmobilier.entities.EcheancierLocation;
import com.example.gestionimmobilier.entities.Location;  // ✅ BON IMPORT
import com.example.gestionimmobilier.exception.BusinessException;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.EcheancierLocationRepository;
import com.example.gestionimmobilier.repositories.LocationRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EcheancierLocationServiceImpl implements EcheancierLocationService {
    
    private final EcheancierLocationRepository echeancierLocationRepository;
    private final LocationRepository locationRepository;
    
    private final NotificationService notificationService;  // ✅ AJOUTÉ

    public EcheancierLocationServiceImpl(EcheancierLocationRepository echeancierLocationRepository,
                                         LocationRepository locationRepository,
                                         NotificationService notificationService) {  // ✅ AJOUTÉ
        this.echeancierLocationRepository = echeancierLocationRepository;
        this.locationRepository = locationRepository;
        this.notificationService = notificationService;
    }
    
    @Override
    public EcheancierResponseDTO createEcheance(EcheancierRequestDTO dto) {
        // ✅ CORRECTION : Récupérer la location
        Location location = locationRepository.findById(dto.getLocationId())
            .orElseThrow(() -> new ResourceNotFoundException("Location non trouvée avec l'ID: " + dto.getLocationId()));
        
        EcheancierLocation echeance = new EcheancierLocation();
        echeance.setLocation(location);  // ✅ Plus d'erreur
        echeance.setMoisAnnee(dto.getMoisAnnee());
        echeance.setMontantDu(dto.getMontantDu());
        echeance.setPaye(dto.getPaye() != null ? dto.getPaye() : false);
        echeance.setDatePaiement(dto.getDatePaiement());
        
        EcheancierLocation savedEcheance = echeancierLocationRepository.save(echeance);
        
        // ✅ NOTIFICATION : Si l'échéance est impayée
        if (!savedEcheance.getPaye()) {
            notificationService.notifyLoyerImpaye(savedEcheance);
        }
        
        return mapToResponseDTO(savedEcheance);
  
    }
    
    @Override
    public EcheancierResponseDTO updateEcheance(Long id, EcheancierRequestDTO dto) {
        EcheancierLocation echeance = echeancierLocationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Échéance non trouvée avec l'ID: " + id));
        
        if (echeance.getPaye() && dto.getPaye() != null && !dto.getPaye()) {
            throw new BusinessException("Une échéance déjà payée ne peut pas être marquée comme impayée !");
        }
        
        if (dto.getMontantDu() != null) {
            echeance.setMontantDu(dto.getMontantDu());
        }
        
        if (dto.getPaye() != null) {
            echeance.setPaye(dto.getPaye());
            if (dto.getPaye()) {
                echeance.setDatePaiement(LocalDate.now());
            }
        }
        
        EcheancierLocation updatedEcheance = echeancierLocationRepository.save(echeance);
        return mapToResponseDTO(updatedEcheance);
    }
    
    @Override
    public void deleteEcheance(Long id) {
        EcheancierLocation echeance = echeancierLocationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Échéance non trouvée avec l'ID: " + id));
        echeancierLocationRepository.delete(echeance);
    }
    
    @Override
    public EcheancierResponseDTO getEcheanceById(Long id) {
        EcheancierLocation echeance = echeancierLocationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Échéance non trouvée avec l'ID: " + id));
        return mapToResponseDTO(echeance);
    }
    
    @Override
    public List<EcheancierResponseDTO> getEcheancesByLocation(Long locationId) {
        return echeancierLocationRepository.findByLocationIdOrderByMoisAnneeAsc(locationId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<EcheancierResponseDTO> getImpayesByLocation(Long locationId) {
        return echeancierLocationRepository.findImpayesByLocationId(locationId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<EcheancierResponseDTO> getAllImpayes() {
        return echeancierLocationRepository.findImpayesEnRetard().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public EcheancierResponseDTO marquerPayee(Long id, LocalDate datePaiement) {
        EcheancierLocation echeance = echeancierLocationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Échéance non trouvée avec l'ID: " + id));
        
        if (echeance.getPaye()) {
            throw new BusinessException("Cette échéance est déjà payée !");
        }
        
        echeance.setPaye(true);
        echeance.setDatePaiement(datePaiement != null ? datePaiement : LocalDate.now());
        
        EcheancierLocation updatedEcheance = echeancierLocationRepository.save(echeance);
        return mapToResponseDTO(updatedEcheance);
    }
    
    @Override
    public long countImpayesByLocation(Long locationId) {
        return echeancierLocationRepository.countByLocationIdAndPayeFalse(locationId);
    }
    
    @Override
    public Double totalImpayesByLocation(Long locationId) {
        List<EcheancierLocation> impayes = echeancierLocationRepository.findImpayesByLocationId(locationId);
        return impayes.stream()
            .mapToDouble(EcheancierLocation::getMontantDu)
            .sum();
    }
    
    // =============================================
    // MÉTHODE DE MAPPING
    // =============================================
    
    private EcheancierResponseDTO mapToResponseDTO(EcheancierLocation echeance) {
        EcheancierResponseDTO dto = new EcheancierResponseDTO();
        dto.setId(echeance.getId());
        dto.setLocationId(echeance.getLocation().getId());
        
        Bien bien = echeance.getLocation().getBien();
        if (bien != null) {
            dto.setBienReference(bien.getReference());
        }
        
        Client locataire = echeance.getLocation().getLocataire();
        if (locataire != null) {
            dto.setLocataireNom(locataire.getNom());
        }
        
        dto.setMoisAnnee(echeance.getMoisAnnee());
        dto.setMontantDu(echeance.getMontantDu());
        dto.setPaye(echeance.getPaye());
        dto.setDatePaiement(echeance.getDatePaiement());
        
        return dto;
    }
}