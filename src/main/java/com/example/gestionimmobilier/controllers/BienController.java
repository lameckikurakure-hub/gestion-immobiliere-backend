package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.BienRequestDTO;
import com.example.gestionimmobilier.dtos.BienResponseDTO;
import com.example.gestionimmobilier.dtos.BienSearchDTO;
import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.TypeBien;
import com.example.gestionimmobilier.entities.Utilisateur;
import com.example.gestionimmobilier.services.BienService;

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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/biens")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Biens", description = "Gestion des biens immobiliers")
@SecurityRequirement(name = "BearerToken")
public class BienController {

    private final BienService bienService;

    public BienController(BienService bienService) {
        this.bienService = bienService;
    }

    @Operation(
        summary = "Créer un nouveau bien",
        description = "Ajoute un bien immobilier dans le catalogue (Agent ou Admin)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Bien créé avec succès",
            content = @Content(schema = @Schema(implementation = BienResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides - Référence déjà existante ou champs manquants"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Accès refusé - Rôle Agent ou Admin requis"
        )
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<BienResponseDTO> createBien(@Valid @RequestBody BienRequestDTO dto) {
        return new ResponseEntity<>(bienService.createBien(dto), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Récupérer tous les biens",
        description = "Retourne la liste complète des biens immobiliers"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des biens récupérée avec succès"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getAllBiens() {
        return ResponseEntity.ok(bienService.getAllBiens());
    }

    @Operation(
        summary = "Récupérer un bien par son ID",
        description = "Retourne les détails d'un bien spécifique"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Bien trouvé",
            content = @Content(schema = @Schema(implementation = BienResponseDTO.class))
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
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<BienResponseDTO> getBienById(@Parameter(description = "ID du bien") @PathVariable Long id) {
        return ResponseEntity.ok(bienService.getBienById(id));
    }

    @Operation(
        summary = "Mettre à jour un bien",
        description = "Modifie les informations d'un bien existant"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Bien mis à jour avec succès",
            content = @Content(schema = @Schema(implementation = BienResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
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
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<BienResponseDTO> updateBien(
            @Parameter(description = "ID du bien") @PathVariable Long id,
            @Valid @RequestBody BienRequestDTO dto) {
        return ResponseEntity.ok(bienService.updateBien(id, dto));
    }

    @Operation(
        summary = "Supprimer un bien",
        description = "Supprime un bien immobilier (seulement s'il n'est pas vendu ou loué)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Bien supprimé avec succès"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Impossible de supprimer - Bien vendu ou loué"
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
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteBien(@Parameter(description = "ID du bien") @PathVariable Long id) {
        bienService.deleteBien(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Changer le statut d'un bien",
        description = "Met à jour le statut (DISPONIBLE, VENDU, LOUE, EN_OFFRE)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Statut mis à jour avec succès",
            content = @Content(schema = @Schema(implementation = BienResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Transition de statut invalide"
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
    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<BienResponseDTO> changerStatut(
            @Parameter(description = "ID du bien") @PathVariable Long id,
            @Parameter(description = "Nouveau statut") @RequestParam StatutBien nouveauStatut) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Long utilisateurId = ((Utilisateur) auth.getPrincipal()).getId();
        return ResponseEntity.ok(bienService.changerStatut(id, nouveauStatut, utilisateurId));
    }

    @Operation(
        summary = "Rechercher des biens",
        description = "Filtre les biens selon plusieurs critères (type, ville, statut, prix)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Résultats de recherche"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> searchBiens(@RequestBody BienSearchDTO searchDTO) {
        return ResponseEntity.ok(bienService.searchBiens(searchDTO));
    }

    @Operation(
        summary = "Récupérer les biens disponibles",
        description = "Retourne tous les biens avec le statut DISPONIBLE"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des biens disponibles"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/disponibles")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getBiensDisponibles() {
        return ResponseEntity.ok(bienService.getBiensDisponibles());
    }

    @Operation(
        summary = "Compter les biens par statut",
        description = "Retourne le nombre de biens pour un statut donné"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Nombre de biens"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/stats/count-by-statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countByStatut(@PathVariable StatutBien statut) {
        return ResponseEntity.ok(bienService.countByStatut(statut));
    }
}