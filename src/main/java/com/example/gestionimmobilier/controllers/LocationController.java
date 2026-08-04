package com.example.gestionimmobilier.controllers;


import com.example.gestionimmobilier.dtos.LocationRequestDTO;
import com.example.gestionimmobilier.dtos.LocationResponseDTO;
import com.example.gestionimmobilier.entities.StatutLocation;
import com.example.gestionimmobilier.services.LocationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Locations", description = "Gestion des locations (baux)")
@SecurityRequirement(name = "BearerToken")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @Operation(
        summary = "Créer une nouvelle location",
        description = "Enregistre un bail de location avec échéancier automatique"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Location créée avec succès",
            content = @Content(schema = @Schema(implementation = LocationResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides - Bien déjà vendu ou loué"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<LocationResponseDTO> createLocation(@Valid @RequestBody LocationRequestDTO dto) {
        return new ResponseEntity<>(locationService.createLocation(dto), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Mettre à jour une location",
        description = "Modifie les informations d'une location"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Location mise à jour avec succès",
            content = @Content(schema = @Schema(implementation = LocationResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Location non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<LocationResponseDTO> updateLocation(
            @Parameter(description = "ID de la location") @PathVariable Long id,
            @Valid @RequestBody LocationRequestDTO dto) {
        return ResponseEntity.ok(locationService.updateLocation(id, dto));
    }

    @Operation(
        summary = "Changer le statut d'une location",
        description = "Met à jour le statut (ACTIF → TERMINE ou RESILIE)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Statut mis à jour avec succès",
            content = @Content(schema = @Schema(implementation = LocationResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Location non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<LocationResponseDTO> updateStatut(
            @Parameter(description = "ID de la location") @PathVariable Long id,
            @Parameter(description = "Nouveau statut") @RequestParam StatutLocation statut) {
        return ResponseEntity.ok(locationService.updateStatut(id, statut));
    }

    @Operation(
        summary = "Supprimer une location",
        description = "Supprime une location (seulement si elle n'est pas active)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Location supprimée avec succès"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Impossible de supprimer une location active"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Location non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteLocation(@Parameter(description = "ID de la location") @PathVariable Long id) {
        locationService.deleteLocation(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Récupérer toutes les locations",
        description = "Retourne la liste complète des locations"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des locations récupérée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getAllLocations() {
        return ResponseEntity.ok(locationService.getAllLocations());
    }

    @Operation(
        summary = "Récupérer les locations actives",
        description = "Retourne la liste des locations actives"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des locations actives"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/actives")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getLocationsActives() {
        return ResponseEntity.ok(locationService.getLocationsActives());
    }

    @Operation(
        summary = "Locations avec impayés",
        description = "Retourne les locations ayant des loyers impayés"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des locations avec impayés"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/avec-impayes")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<LocationResponseDTO>> getLocationsWithImpayes() {
        return ResponseEntity.ok(locationService.getLocationsWithImpayes());
    }
}