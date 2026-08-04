package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.HistoriqueStatutRequestDTO;
import com.example.gestionimmobilier.dtos.HistoriqueStatutResponseDTO;
import com.example.gestionimmobilier.services.HistoriqueStatutBienService;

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

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/historique-statuts")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Historique des statuts", description = "Suivi des changements de statut des biens")
@SecurityRequirement(name = "BearerToken")
public class HistoriqueStatutBienController {

    private final HistoriqueStatutBienService historiqueStatutBienService;

    public HistoriqueStatutBienController(HistoriqueStatutBienService historiqueStatutBienService) {
        this.historiqueStatutBienService = historiqueStatutBienService;
    }

    @Operation(
        summary = "Enregistrer un changement de statut",
        description = "Enregistre un changement de statut d'un bien avec l'utilisateur qui l'a effectué"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Changement enregistré avec succès",
            content = @Content(schema = @Schema(implementation = HistoriqueStatutResponseDTO.class))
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
    public ResponseEntity<HistoriqueStatutResponseDTO> enregistrerChangement(
            @Valid @RequestBody HistoriqueStatutRequestDTO dto) {
        return new ResponseEntity<>(historiqueStatutBienService.enregistrerChangement(dto), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Historique d'un bien",
        description = "Retourne tout l'historique des statuts d'un bien"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Historique récupéré avec succès"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Bien non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/bien/{bienId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<HistoriqueStatutResponseDTO>> getHistoriqueByBien(
            @Parameter(description = "ID du bien") @PathVariable Long bienId) {
        return ResponseEntity.ok(historiqueStatutBienService.getHistoriqueByBien(bienId));
    }

    @Operation(
        summary = "Dernier statut d'un bien",
        description = "Retourne le dernier statut enregistré pour un bien"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Dernier statut récupéré",
            content = @Content(schema = @Schema(implementation = HistoriqueStatutResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Aucun historique trouvé pour ce bien"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/bien/{bienId}/dernier")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<HistoriqueStatutResponseDTO> getDernierStatutByBien(
            @Parameter(description = "ID du bien") @PathVariable Long bienId) {
        return ResponseEntity.ok(historiqueStatutBienService.getDernierStatutByBien(bienId));
    }

    @Operation(
        summary = "Historique par utilisateur",
        description = "Retourne tous les changements effectués par un utilisateur spécifique"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Historique récupéré avec succès"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Accès refusé - Rôle Admin requis"
        )
    })
    @GetMapping("/utilisateur/{utilisateurId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<HistoriqueStatutResponseDTO>> getHistoriqueByUtilisateur(
            @Parameter(description = "ID de l'utilisateur") @PathVariable Long utilisateurId) {
        return ResponseEntity.ok(historiqueStatutBienService.getHistoriqueByUtilisateur(utilisateurId));
    }

    @Operation(
        summary = "Historique entre deux dates",
        description = "Retourne les changements de statut sur une période donnée"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Historique récupéré avec succès"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/between-dates")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<HistoriqueStatutResponseDTO>> getHistoriqueBetweenDates(
            @Parameter(description = "Date de début") @RequestParam LocalDateTime debut,
            @Parameter(description = "Date de fin") @RequestParam LocalDateTime fin) {
        return ResponseEntity.ok(historiqueStatutBienService.getHistoriqueBetweenDates(debut, fin));
    }

    @Operation(
        summary = "Compter les changements d'un bien",
        description = "Retourne le nombre total de changements de statut pour un bien"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Nombre de changements"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Bien non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/bien/{bienId}/count")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countChangementsByBien(
            @Parameter(description = "ID du bien") @PathVariable Long bienId) {
        return ResponseEntity.ok(historiqueStatutBienService.countChangementsByBien(bienId));
    }
}