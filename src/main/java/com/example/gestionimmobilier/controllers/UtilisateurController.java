package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.RegisterRequestDTO;
import com.example.gestionimmobilier.dtos.UtilisateurResponseDTO;
import com.example.gestionimmobilier.entities.Role;
import com.example.gestionimmobilier.services.UtilisateurService;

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
@RequestMapping("/api/utilisateurs")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Utilisateurs", description = "Gestion des utilisateurs (Admin et Agent)")
@SecurityRequirement(name = "BearerToken")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @Operation(
        summary = "Récupérer tous les utilisateurs",
        description = "Retourne la liste complète des utilisateurs (réservé aux administrateurs)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des utilisateurs récupérée avec succès"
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
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UtilisateurResponseDTO>> getAllUtilisateurs() {
        return ResponseEntity.ok(utilisateurService.getAllUtilisateurs());
    }

    @Operation(
        summary = "Récupérer un utilisateur par son ID",
        description = "Retourne les détails d'un utilisateur spécifique"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Utilisateur trouvé",
            content = @Content(schema = @Schema(implementation = UtilisateurResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Utilisateur non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Accès refusé - Rôle Admin ou Agent requis"
        )
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<UtilisateurResponseDTO> getUtilisateurById(
            @Parameter(description = "ID de l'utilisateur") @PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.getUtilisateurById(id));
    }

    @Operation(
        summary = "Récupérer les utilisateurs par rôle",
        description = "Retourne la liste des utilisateurs ayant un rôle spécifique (ADMIN ou AGENT)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des utilisateurs récupérée avec succès"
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
    @GetMapping("/role/{role}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UtilisateurResponseDTO>> getUtilisateursByRole(
            @Parameter(description = "Rôle (ADMIN ou AGENT)") @PathVariable Role role) {
        return ResponseEntity.ok(utilisateurService.getUtilisateursByRole(role));
    }

    @Operation(
        summary = "Mettre à jour un utilisateur",
        description = "Modifie les informations d'un utilisateur existant"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Utilisateur mis à jour avec succès",
            content = @Content(schema = @Schema(implementation = UtilisateurResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides - Email déjà utilisé"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Utilisateur non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Accès refusé - Rôle Admin ou Agent requis"
        )
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<UtilisateurResponseDTO> updateUtilisateur(
            @Parameter(description = "ID de l'utilisateur") @PathVariable Long id,
            @Valid @RequestBody RegisterRequestDTO dto) {
        return ResponseEntity.ok(utilisateurService.updateUtilisateur(id, dto));
    }

    @Operation(
        summary = "Supprimer un utilisateur",
        description = "Supprime un utilisateur (réservé aux administrateurs)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Utilisateur supprimé avec succès"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Impossible de supprimer le dernier administrateur"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Utilisateur non trouvé"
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
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUtilisateur(
            @Parameter(description = "ID de l'utilisateur") @PathVariable Long id) {
        utilisateurService.deleteUtilisateur(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Compter les agents",
        description = "Retourne le nombre total d'agents dans le système"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Nombre d'agents"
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
    @GetMapping("/stats/count-agents")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Long> countAgents() {
        return ResponseEntity.ok(utilisateurService.countAgents());
    }

    @Operation(
        summary = "Compter les administrateurs",
        description = "Retourne le nombre total d'administrateurs dans le système"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Nombre d'administrateurs"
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
    @GetMapping("/stats/count-admins")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Long> countAdmins() {
        return ResponseEntity.ok(utilisateurService.countAdmins());
    }
}