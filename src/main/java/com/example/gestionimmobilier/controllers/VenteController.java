package com.example.gestionimmobilier.controllers;


import com.example.gestionimmobilier.dtos.VenteRequestDTO;
import com.example.gestionimmobilier.dtos.VenteResponseDTO;
import com.example.gestionimmobilier.entities.StatutVente;
import com.example.gestionimmobilier.services.VenteService;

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
@RequestMapping("/api/ventes")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Ventes", description = "Gestion des ventes immobilières")
@SecurityRequirement(name = "BearerToken")
public class VenteController {

    private final VenteService venteService;

    public VenteController(VenteService venteService) {
        this.venteService = venteService;
    }

    @Operation(
        summary = "Créer une nouvelle vente",
        description = "Enregistre une vente (offre, compromis ou acte)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Vente créée avec succès",
            content = @Content(schema = @Schema(implementation = VenteResponseDTO.class))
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
    public ResponseEntity<VenteResponseDTO> createVente(@Valid @RequestBody VenteRequestDTO dto) {
        return new ResponseEntity<>(venteService.createVente(dto), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Mettre à jour une vente",
        description = "Modifie les informations d'une vente (statut, prix, etc.)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Vente mise à jour avec succès",
            content = @Content(schema = @Schema(implementation = VenteResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Vente non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<VenteResponseDTO> updateVente(
            @Parameter(description = "ID de la vente") @PathVariable Long id,
            @Valid @RequestBody VenteRequestDTO dto) {
        return ResponseEntity.ok(venteService.updateVente(id, dto));
    }

    @Operation(
        summary = "Changer le statut d'une vente",
        description = "Met à jour le statut (OFFRE → COMPROMIS → ACTE)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Statut mis à jour avec succès",
            content = @Content(schema = @Schema(implementation = VenteResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Transition de statut invalide"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Vente non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<VenteResponseDTO> updateStatut(
            @Parameter(description = "ID de la vente") @PathVariable Long id,
            @Parameter(description = "Nouveau statut") @RequestParam StatutVente statut) {
        return ResponseEntity.ok(venteService.updateStatut(id, statut));
    }

    @Operation(
        summary = "Supprimer une vente",
        description = "Supprime une vente (seulement si elle n'est pas finalisée)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Vente supprimée avec succès"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Impossible de supprimer une vente finalisée"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Vente non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteVente(@Parameter(description = "ID de la vente") @PathVariable Long id) {
        venteService.deleteVente(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Récupérer toutes les ventes",
        description = "Retourne la liste complète des ventes"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des ventes récupérée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<VenteResponseDTO>> getAllVentes() {
        return ResponseEntity.ok(venteService.getAllVentes());
    }

    @Operation(
        summary = "Récupérer une vente par son ID",
        description = "Retourne les détails d'une vente spécifique"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Vente trouvée",
            content = @Content(schema = @Schema(implementation = VenteResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Vente non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<VenteResponseDTO> getVenteById(@Parameter(description = "ID de la vente") @PathVariable Long id) {
        return ResponseEntity.ok(venteService.getVenteById(id));
    }

    @Operation(
        summary = "Ventes du mois",
        description = "Retourne les ventes enregistrées dans le mois en cours"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des ventes du mois"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/du-mois")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<VenteResponseDTO>> getVentesDuMois() {
        return ResponseEntity.ok(venteService.getVentesDuMois());
    }

    @Operation(
        summary = "Compter les ventes par statut",
        description = "Retourne le nombre de ventes pour un statut donné"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Nombre de ventes"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/stats/count-by-statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countByStatut(@PathVariable StatutVente statut) {
        return ResponseEntity.ok(venteService.countByStatut(statut));
    }
}