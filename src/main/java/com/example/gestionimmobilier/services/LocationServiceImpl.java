package com.example.gestionimmobilier.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.LocationRequestDTO;
import com.example.gestionimmobilier.dtos.LocationResponseDTO;
import com.example.gestionimmobilier.entities.Bien;
import com.example.gestionimmobilier.entities.Client;
import com.example.gestionimmobilier.entities.EcheancierLocation;
import com.example.gestionimmobilier.entities.Location;
import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.StatutLocation;
import com.example.gestionimmobilier.exception.BusinessException;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.BienRepository;
import com.example.gestionimmobilier.repositories.ClientRepository;
import com.example.gestionimmobilier.repositories.EcheancierLocationRepository;
import com.example.gestionimmobilier.repositories.HistoriqueStatutBienRepository;
import com.example.gestionimmobilier.repositories.LocationRepository;
import com.example.gestionimmobilier.repositories.UtilisateurRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LocationServiceImpl implements LocationService {
    
    private final LocationRepository locationRepository;
    private final BienRepository bienRepository;
    private final ClientRepository clientRepository;
    private final EcheancierLocationRepository echeancierLocationRepository;
    private final HistoriqueStatutBienRepository historiqueStatutBienRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final NotificationService notificationService;

    public LocationServiceImpl(LocationRepository locationRepository,
                               BienRepository bienRepository,
                               ClientRepository clientRepository,
                               EcheancierLocationRepository echeancierLocationRepository,
                               HistoriqueStatutBienRepository historiqueStatutBienRepository,
                               UtilisateurRepository utilisateurRepository,
                               NotificationService notificationService) {
        this.locationRepository = locationRepository;
        this.bienRepository = bienRepository;
        this.clientRepository = clientRepository;
        this.echeancierLocationRepository = echeancierLocationRepository;
        this.historiqueStatutBienRepository = historiqueStatutBienRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.notificationService = notificationService;
    }
    
    @Override
    public LocationResponseDTO createLocation(LocationRequestDTO dto) {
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
        if (locationRepository.existsByBienId(bien.getId())) {
            throw new BusinessException("Une location est déjà en cours pour ce bien !");
        }
        
        // 3. Vérifier que le locataire existe
        Client locataire = clientRepository.findById(dto.getLocataireId())
            .orElseThrow(() -> new ResourceNotFoundException("Locataire non trouvé avec l'ID: " + dto.getLocataireId()));
        
        // 4. Vérifier que le bailleur existe
        Client bailleur = clientRepository.findById(dto.getBailleurId())
            .orElseThrow(() -> new ResourceNotFoundException("Bailleur non trouvé avec l'ID: " + dto.getBailleurId()));
        
        // 5. Créer la location
        Location location = new Location();
        location.setBien(bien);
        location.setLocataire(locataire);
        location.setBailleur(bailleur);
        location.setDateDebut(dto.getDateDebut());
        location.setDureeMois(dto.getDureeMois());
        location.setLoyerMensuel(dto.getLoyerMensuel());
        location.setChargesMensuelles(dto.getChargesMensuelles() != null ? dto.getChargesMensuelles() : 0.0);
        location.setDepotGarantie(dto.getDepotGarantie());
        location.setStatut(StatutLocation.ACTIF);
        location.setDateCreation(LocalDateTime.now());
        
        // Calculer la date de fin
        location.setDateFin(dto.getDateDebut().plusMonths(dto.getDureeMois()));
        
        // 6. Sauvegarder
        Location savedLocation = locationRepository.save(location);
        
        // 7. Mettre à jour le statut du bien
        bien.setStatut(StatutBien.LOUE);
        bien.setLoyerMensuel(dto.getLoyerMensuel());
        bienRepository.save(bien);
        
        // 8. Générer l'échéancier
        genererEcheancier(savedLocation);
        
        // ✅ NOTIFICATION : Bien loué (PLACÉ AVANT LE return)
        notificationService.notifyBienLoue(bien, savedLocation);
        
        return mapToResponseDTO(savedLocation);
    }
    
    @Override
    public LocationResponseDTO updateLocation(Long id, LocationRequestDTO dto) {
        Location location = locationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Location non trouvée avec l'ID: " + id));
        
        if (location.getStatut() != StatutLocation.ACTIF) {
            throw new BusinessException("Impossible de modifier une location non active !");
        }
        
        if (dto.getLocataireId() != null) {
            Client locataire = clientRepository.findById(dto.getLocataireId())
                .orElseThrow(() -> new ResourceNotFoundException("Locataire non trouvé"));
            location.setLocataire(locataire);
        }
        
        if (dto.getBailleurId() != null) {
            Client bailleur = clientRepository.findById(dto.getBailleurId())
                .orElseThrow(() -> new ResourceNotFoundException("Bailleur non trouvé"));
            location.setBailleur(bailleur);
        }
        
        if (dto.getLoyerMensuel() != null) {
            location.setLoyerMensuel(dto.getLoyerMensuel());
        }
        
        if (dto.getChargesMensuelles() != null) {
            location.setChargesMensuelles(dto.getChargesMensuelles());
        }
        
        Location updatedLocation = locationRepository.save(location);
        return mapToResponseDTO(updatedLocation);
    }
    
    @Override
    public LocationResponseDTO updateStatut(Long id, StatutLocation nouveauStatut) {
        Location location = locationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Location non trouvée avec l'ID: " + id));
        
        if (location.getStatut() == StatutLocation.TERMINE && nouveauStatut != StatutLocation.TERMINE) {
            throw new BusinessException("Une location terminée ne peut pas changer de statut !");
        }
        
        location.setStatut(nouveauStatut);
        Location updatedLocation = locationRepository.save(location);
        
        // Si la location est terminée, libérer le bien
        if (nouveauStatut == StatutLocation.TERMINE || nouveauStatut == StatutLocation.RESILIE) {
            Bien bien = location.getBien();
            bien.setStatut(StatutBien.DISPONIBLE);
            bien.setLoyerMensuel(null);
            bienRepository.save(bien);
        }
        
        return mapToResponseDTO(updatedLocation);
    }
    
    @Override
    public void deleteLocation(Long id) {
        Location location = locationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Location non trouvée avec l'ID: " + id));
        
        if (location.getStatut() == StatutLocation.ACTIF) {
            throw new BusinessException("Impossible de supprimer une location active !");
        }
        
        // Supprimer l'échéancier
        echeancierLocationRepository.deleteByLocationId(id);
        
        locationRepository.delete(location);
    }
    
    @Override
    public LocationResponseDTO getLocationById(Long id) {
        Location location = locationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Location non trouvée avec l'ID: " + id));
        return mapToResponseDTO(location);
    }
    
    @Override
    public List<LocationResponseDTO> getAllLocations() {
        return locationRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<LocationResponseDTO> getLocationsByStatut(StatutLocation statut) {
        return locationRepository.findByStatut(statut).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<LocationResponseDTO> getLocationsByLocataire(Long locataireId) {
        return locationRepository.findByLocataireId(locataireId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<LocationResponseDTO> getLocationsByBailleur(Long bailleurId) {
        return locationRepository.findByBailleurId(bailleurId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<LocationResponseDTO> getLocationsActives() {
        return locationRepository.findLocationsActives().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<LocationResponseDTO> getLocationsExpirantBientot(int jours) {
        LocalDate dateLimite = LocalDate.now().plusDays(jours);
        return locationRepository.findLocationsExpirantBientot(dateLimite).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<LocationResponseDTO> getLocationsWithImpayes() {
        return locationRepository.findLocationsWithImpayes().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public long countByStatut(StatutLocation statut) {
        return locationRepository.countByStatut(statut);
    }
    
    @Override
    public boolean isBienDisponible(Long bienId) {
        return !locationRepository.existsByBienId(bienId);
    }
    
    @Override
    public boolean existsByBienId(Long bienId) {
        return locationRepository.existsByBienId(bienId);
    }
    
    // =============================================
    // MÉTHODES PRIVÉES
    // =============================================
    
    private void genererEcheancier(Location location) {
        LocalDate dateCourante = location.getDateDebut();
        LocalDate dateFin = location.getDateFin();
        
        while (!dateCourante.isAfter(dateFin)) {
            EcheancierLocation echeance = new EcheancierLocation();
            echeance.setLocation(location);
            echeance.setMoisAnnee(dateCourante);
            echeance.setMontantDu(location.getLoyerMensuel() + location.getChargesMensuelles());
            echeance.setPaye(false);
            
            echeancierLocationRepository.save(echeance);
            
            dateCourante = dateCourante.plusMonths(1);
        }
    }
    
    private LocationResponseDTO mapToResponseDTO(Location location) {
        LocationResponseDTO dto = new LocationResponseDTO();
        dto.setId(location.getId());
        
        if (location.getBien() != null) {
            dto.setBienId(location.getBien().getId());
            dto.setBienReference(location.getBien().getReference());
            dto.setBienAdresse(location.getBien().getAdresse() + ", " + 
                               location.getBien().getCodePostal() + " " + 
                               location.getBien().getVille());
        }
        
        if (location.getLocataire() != null) {
            dto.setLocataireId(location.getLocataire().getId());
            dto.setLocataireNom(location.getLocataire().getNom());
            dto.setLocatairePrenom(location.getLocataire().getPrenom());
        }
        
        if (location.getBailleur() != null) {
            dto.setBailleurId(location.getBailleur().getId());
            dto.setBailleurNom(location.getBailleur().getNom());
            dto.setBailleurPrenom(location.getBailleur().getPrenom());
        }
        
        dto.setDateDebut(location.getDateDebut());
        dto.setDateFin(location.getDateFin());
        dto.setDureeMois(location.getDureeMois());
        dto.setLoyerMensuel(location.getLoyerMensuel());
        dto.setChargesMensuelles(location.getChargesMensuelles());
        dto.setDepotGarantie(location.getDepotGarantie());
        dto.setStatut(location.getStatut());
        dto.setDateCreation(location.getDateCreation());
        
        return dto;
    }
}