package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.EcheancierRequestDTO;
import com.example.gestionimmobilier.dtos.EcheancierResponseDTO;
import com.example.gestionimmobilier.services.EcheancierLocationService;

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
@RequestMapping("/api/echeanciers")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Échéanciers", description = "Gestion des échéanciers de loyers")
@SecurityRequirement(name = "BearerToken")
public class EcheancierController {

    private final EcheancierLocationService echeancierLocationService;

    public EcheancierController(EcheancierLocationService echeancierLocationService) {
        this.echeancierLocationService = echeancierLocationService;
    }

    @Operation(
        summary = "Créer une échéance",
        description = "Ajoute une nouvelle échéance à l'échéancier d'une location"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Échéance créée avec succès",
            content = @Content(schema = @Schema(implementation = EcheancierResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<EcheancierResponseDTO> createEcheance(@Valid @RequestBody EcheancierRequestDTO dto) {
        return new ResponseEntity<>(echeancierLocationService.createEcheance(dto), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Mettre à jour une échéance",
        description = "Modifie les informations d'une échéance"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Échéance mise à jour avec succès",
            content = @Content(schema = @Schema(implementation = EcheancierResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Échéance non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<EcheancierResponseDTO> updateEcheance(
            @Parameter(description = "ID de l'échéance") @PathVariable Long id,
            @Valid @RequestBody EcheancierRequestDTO dto) {
        return ResponseEntity.ok(echeancierLocationService.updateEcheance(id, dto));
    }

    @Operation(
        summary = "Supprimer une échéance",
        description = "Supprime une échéance"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Échéance supprimée avec succès"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Échéance non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteEcheance(@Parameter(description = "ID de l'échéance") @PathVariable Long id) {
        echeancierLocationService.deleteEcheance(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Récupérer une échéance par son ID",
        description = "Retourne les détails d'une échéance spécifique"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Échéance trouvée",
            content = @Content(schema = @Schema(implementation = EcheancierResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Échéance non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<EcheancierResponseDTO> getEcheanceById(@Parameter(description = "ID de l'échéance") @PathVariable Long id) {
        return ResponseEntity.ok(echeancierLocationService.getEcheanceById(id));
    }

    @Operation(
        summary = "Échéancier d'une location",
        description = "Retourne toutes les échéances d'une location"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des échéances récupérée"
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
    public ResponseEntity<List<EcheancierResponseDTO>> getEcheancesByLocation(
            @Parameter(description = "ID de la location") @PathVariable Long locationId) {
        return ResponseEntity.ok(echeancierLocationService.getEcheancesByLocation(locationId));
    }

    @Operation(
        summary = "Impayés d'une location",
        description = "Retourne les échéances impayées d'une location"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des impayés récupérée"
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
    @GetMapping("/location/{locationId}/impayes")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<EcheancierResponseDTO>> getImpayesByLocation(
            @Parameter(description = "ID de la location") @PathVariable Long locationId) {
        return ResponseEntity.ok(echeancierLocationService.getImpayesByLocation(locationId));
    }

    @Operation(
        summary = "Tous les impayés",
        description = "Retourne toutes les échéances impayées de toutes les locations"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des impayés récupérée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/impayes")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<EcheancierResponseDTO>> getAllImpayes() {
        return ResponseEntity.ok(echeancierLocationService.getAllImpayes());
    }

    @Operation(
        summary = "Marquer une échéance comme payée",
        description = "Valide le paiement d'une échéance"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Échéance marquée comme payée",
            content = @Content(schema = @Schema(implementation = EcheancierResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Échéance déjà payée"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Échéance non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PatchMapping("/{id}/payer")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<EcheancierResponseDTO> marquerPayee(
            @Parameter(description = "ID de l'échéance") @PathVariable Long id,
            @Parameter(description = "Date de paiement") @RequestParam(required = false) LocalDate datePaiement) {
        return ResponseEntity.ok(echeancierLocationService.marquerPayee(id, datePaiement));
    }

    @Operation(
        summary = "Compter les impayés d'une location",
        description = "Retourne le nombre d'échéances impayées pour une location"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Nombre d'impayés"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/location/{locationId}/impayes/count")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countImpayesByLocation(
            @Parameter(description = "ID de la location") @PathVariable Long locationId) {
        return ResponseEntity.ok(echeancierLocationService.countImpayesByLocation(locationId));
    }

    @Operation(
        summary = "Total des impayés d'une location",
        description = "Calcule le montant total des impayés pour une location"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Montant total des impayés"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/location/{locationId}/impayes/total")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Double> totalImpayesByLocation(
            @Parameter(description = "ID de la location") @PathVariable Long locationId) {
        return ResponseEntity.ok(echeancierLocationService.totalImpayesByLocation(locationId));
    }
}