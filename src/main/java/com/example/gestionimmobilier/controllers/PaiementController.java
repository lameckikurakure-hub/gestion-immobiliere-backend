package com.example.gestionimmobilier.controllers;


import com.example.gestionimmobilier.dtos.PaiementRequestDTO;
import com.example.gestionimmobilier.dtos.PaiementResponseDTO;
import com.example.gestionimmobilier.services.PaiementService;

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

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Paiements", description = "Gestion des paiements (ventes et locations)")
@SecurityRequirement(name = "BearerToken")
public class PaiementController {

    private final PaiementService paiementService;

    public PaiementController(PaiementService paiementService) {
        this.paiementService = paiementService;
    }

    @Operation(
        summary = "Enregistrer un paiement",
        description = "Enregistre un paiement (acompte pour une vente ou loyer pour une location)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Paiement enregistré avec succès",
            content = @Content(schema = @Schema(implementation = PaiementResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides - Le paiement doit être lié à une vente ou une location"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<PaiementResponseDTO> createPaiement(@Valid @RequestBody PaiementRequestDTO dto) {
        return new ResponseEntity<>(paiementService.createPaiement(dto), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Mettre à jour un paiement",
        description = "Modifie les informations d'un paiement"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Paiement mis à jour avec succès",
            content = @Content(schema = @Schema(implementation = PaiementResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Paiement non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<PaiementResponseDTO> updatePaiement(
            @Parameter(description = "ID du paiement") @PathVariable Long id,
            @Valid @RequestBody PaiementRequestDTO dto) {
        return ResponseEntity.ok(paiementService.updatePaiement(id, dto));
    }

    @Operation(
        summary = "Supprimer un paiement",
        description = "Supprime un paiement"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Paiement supprimé avec succès"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Paiement non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deletePaiement(@Parameter(description = "ID du paiement") @PathVariable Long id) {
        paiementService.deletePaiement(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Récupérer tous les paiements",
        description = "Retourne la liste complète des paiements"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des paiements récupérée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getAllPaiements() {
        return ResponseEntity.ok(paiementService.getAllPaiements());
    }

    @Operation(
        summary = "Paiements par vente",
        description = "Retourne tous les paiements liés à une vente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des paiements récupérée"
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
    @GetMapping("/vente/{venteId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getPaiementsByVente(@Parameter(description = "ID de la vente") @PathVariable Long venteId) {
        return ResponseEntity.ok(paiementService.getPaiementsByVente(venteId));
    }

    @Operation(
        summary = "Paiements par location",
        description = "Retourne tous les paiements liés à une location"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des paiements récupérée"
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
    @GetMapping("/location/{locationId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getPaiementsByLocation(@Parameter(description = "ID de la location") @PathVariable Long locationId) {
        return ResponseEntity.ok(paiementService.getPaiementsByLocation(locationId));
    }

    @Operation(
        summary = "Paiements du mois",
        description = "Retourne les paiements enregistrés dans le mois en cours"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des paiements du mois"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/du-mois")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getPaiementsDuMois() {
        return ResponseEntity.ok(paiementService.getPaiementsDuMois());
    }

    @Operation(
        summary = "Total des paiements par vente",
        description = "Calcule le montant total des paiements pour une vente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Montant total"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/sum/vente/{venteId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Double> sumByVente(@Parameter(description = "ID de la vente") @PathVariable Long venteId) {
        return ResponseEntity.ok(paiementService.sumByVente(venteId));
    }

    @Operation(
        summary = "Total des paiements par location",
        description = "Calcule le montant total des paiements pour une location"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Montant total"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/sum/location/{locationId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Double> sumByLocation(@Parameter(description = "ID de la location") @PathVariable Long locationId) {
        return ResponseEntity.ok(paiementService.sumByLocation(locationId));
    }
}