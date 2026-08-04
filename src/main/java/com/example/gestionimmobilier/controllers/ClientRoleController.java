package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.ClientRoleDTO;
import com.example.gestionimmobilier.services.ClientRoleService;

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
@RequestMapping("/api/client-roles")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Rôles Clients", description = "Gestion des rôles des clients (ACQUEREUR, VENDEUR, LOCATAIRE, BAILLEUR)")
@SecurityRequirement(name = "BearerToken")
public class ClientRoleController {

    private final ClientRoleService clientRoleService;

    public ClientRoleController(ClientRoleService clientRoleService) {
        this.clientRoleService = clientRoleService;
    }

    @Operation(
        summary = "Ajouter un rôle à un client",
        description = "Attribue un rôle à un client (ACQUEREUR, VENDEUR, LOCATAIRE, BAILLEUR)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Rôle ajouté avec succès",
            content = @Content(schema = @Schema(implementation = ClientRoleDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Rôle déjà attribué ou rôle invalide"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Client non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PostMapping("/{clientId}/roles")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientRoleDTO> addRole(
            @Parameter(description = "ID du client") @PathVariable Long clientId,
            @Valid @RequestBody ClientRoleDTO dto) {
        dto.setClientId(clientId);
        return new ResponseEntity<>(clientRoleService.addRole(clientId, dto.getRole()), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Supprimer un rôle d'un client",
        description = "Retire un rôle spécifique attribué à un client"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Rôle supprimé avec succès"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Client ou rôle non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @DeleteMapping("/{clientId}/roles/{role}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> removeRole(
            @Parameter(description = "ID du client") @PathVariable Long clientId,
            @Parameter(description = "Rôle à supprimer") @PathVariable String role) {
        clientRoleService.removeRole(clientId, role);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Récupérer tous les rôles d'un client",
        description = "Retourne la liste des rôles attribués à un client"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des rôles récupérée"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Client non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/{clientId}/roles")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<String>> getRolesByClient(
            @Parameter(description = "ID du client") @PathVariable Long clientId) {
        return ResponseEntity.ok(clientRoleService.getRolesByClient(clientId));
    }

    @Operation(
        summary = "Vérifier si un client a un rôle",
        description = "Vérifie l'existence d'un rôle spécifique pour un client"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Résultat de la vérification (true/false)"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Client non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/{clientId}/roles/{role}/exists")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Boolean> hasRole(
            @Parameter(description = "ID du client") @PathVariable Long clientId,
            @Parameter(description = "Rôle à vérifier") @PathVariable String role) {
        return ResponseEntity.ok(clientRoleService.hasRole(clientId, role));
    }

    @Operation(
        summary = "Récupérer les clients par rôle",
        description = "Retourne les IDs de tous les clients ayant un rôle spécifique"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des IDs récupérée"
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
    @GetMapping("/role/{role}/clients")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Long>> getClientIdsByRole(
            @Parameter(description = "Rôle recherché") @PathVariable String role) {
        return ResponseEntity.ok(clientRoleService.getClientIdsByRole(role));
    }
}