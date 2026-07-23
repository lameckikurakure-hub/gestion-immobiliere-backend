package com.example.gestionimmobilier.services;


import java.time.LocalDate;
import java.util.List;

import com.example.gestionimmobilier.dtos.LocationRequestDTO;
import com.example.gestionimmobilier.dtos.LocationResponseDTO;
import com.example.gestionimmobilier.entities.StatutLocation;

public interface LocationService {
    
    LocationResponseDTO createLocation(LocationRequestDTO dto);
    LocationResponseDTO updateLocation(Long id, LocationRequestDTO dto);
    LocationResponseDTO updateStatut(Long id, StatutLocation nouveauStatut);
    void deleteLocation(Long id);
    LocationResponseDTO getLocationById(Long id);
    List<LocationResponseDTO> getAllLocations();
    List<LocationResponseDTO> getLocationsByStatut(StatutLocation statut);
    List<LocationResponseDTO> getLocationsByLocataire(Long locataireId);
    List<LocationResponseDTO> getLocationsByBailleur(Long bailleurId);
    List<LocationResponseDTO> getLocationsActives();
    List<LocationResponseDTO> getLocationsExpirantBientot(int jours);
    List<LocationResponseDTO> getLocationsWithImpayes();
    long countByStatut(StatutLocation statut);
    boolean isBienDisponible(Long bienId);
    boolean existsByBienId(Long bienId);
}