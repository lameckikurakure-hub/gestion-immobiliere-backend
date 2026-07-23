package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.LocationRequestDTO;
import com.example.gestionimmobilier.dtos.LocationResponseDTO;
import com.example.gestionimmobilier.entities.StatutLocation;
import com.example.gestionimmobilier.services.LocationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "http://localhost:4200")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<LocationResponseDTO> createLocation(@Valid @RequestBody LocationRequestDTO dto) {
        return new ResponseEntity<>(locationService.createLocation(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<LocationResponseDTO> updateLocation(
            @PathVariable Long id,
            @Valid @RequestBody LocationRequestDTO dto) {
        return ResponseEntity.ok(locationService.updateLocation(id, dto));
    }

    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<LocationResponseDTO> updateStatut(
            @PathVariable Long id,
            @RequestParam StatutLocation statut) {
        return ResponseEntity.ok(locationService.updateStatut(id, statut));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteLocation(@PathVariable Long id) {
        locationService.deleteLocation(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<LocationResponseDTO> getLocationById(@PathVariable Long id) {
        return ResponseEntity.ok(locationService.getLocationById(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getAllLocations() {
        return ResponseEntity.ok(locationService.getAllLocations());
    }

    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getLocationsByStatut(@PathVariable StatutLocation statut) {
        return ResponseEntity.ok(locationService.getLocationsByStatut(statut));
    }

    @GetMapping("/locataire/{locataireId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getLocationsByLocataire(@PathVariable Long locataireId) {
        return ResponseEntity.ok(locationService.getLocationsByLocataire(locataireId));
    }

    @GetMapping("/bailleur/{bailleurId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getLocationsByBailleur(@PathVariable Long bailleurId) {
        return ResponseEntity.ok(locationService.getLocationsByBailleur(bailleurId));
    }

    @GetMapping("/actives")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getLocationsActives() {
        return ResponseEntity.ok(locationService.getLocationsActives());
    }

    @GetMapping("/expirant-bientot")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getLocationsExpirantBientot(
            @RequestParam(defaultValue = "30") int jours) {
        return ResponseEntity.ok(locationService.getLocationsExpirantBientot(jours));
    }

    @GetMapping("/avec-impayes")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getLocationsWithImpayes() {
        return ResponseEntity.ok(locationService.getLocationsWithImpayes());
    }

    @GetMapping("/bien/{bienId}/disponible")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Boolean> isBienDisponible(@PathVariable Long bienId) {
        return ResponseEntity.ok(locationService.isBienDisponible(bienId));
    }

    @GetMapping("/bien/{bienId}/exists")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Boolean> existsByBienId(@PathVariable Long bienId) {
        return ResponseEntity.ok(locationService.existsByBienId(bienId));
    }

    @GetMapping("/stats/count-by-statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countByStatut(@PathVariable StatutLocation statut) {
        return ResponseEntity.ok(locationService.countByStatut(statut));
    }
}