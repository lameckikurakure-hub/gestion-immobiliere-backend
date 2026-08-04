package com.example.gestionimmobilier.controllers;


import com.example.gestionimmobilier.dtos.ClientRequestDTO;
import com.example.gestionimmobilier.dtos.ClientResponseDTO;
import com.example.gestionimmobilier.dtos.ClientRoleDTO;
import com.example.gestionimmobilier.entities.TypeClient;
import com.example.gestionimmobilier.services.ClientService;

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
@RequestMapping("/api/clients")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Clients", description = "Gestion des clients (particuliers et sociétés)")
@SecurityRequirement(name = "BearerToken")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @Operation(
        summary = "Créer un nouveau client",
        description = "Ajoute un client (particulier ou société)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Client créé avec succès",
            content = @Content(schema = @Schema(implementation = ClientResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides - Email déjà utilisé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientResponseDTO> createClient(@Valid @RequestBody ClientRequestDTO dto) {
        return new ResponseEntity<>(clientService.createClient(dto), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Mettre à jour un client",
        description = "Modifie les informations d'un client existant"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Client mis à jour avec succès",
            content = @Content(schema = @Schema(implementation = ClientResponseDTO.class))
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
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientResponseDTO> updateClient(
            @Parameter(description = "ID du client") @PathVariable Long id,
            @Valid @RequestBody ClientRequestDTO dto) {
        return ResponseEntity.ok(clientService.updateClient(id, dto));
    }

    @Operation(
        summary = "Supprimer un client",
        description = "Supprime un client (seulement s'il n'a pas de transactions actives)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Client supprimé avec succès"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Impossible de supprimer - Client avec transactions actives"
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
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteClient(@Parameter(description = "ID du client") @PathVariable Long id) {
        clientService.deleteClient(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Récupérer un client par son ID",
        description = "Retourne les détails d'un client spécifique"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Client trouvé",
            content = @Content(schema = @Schema(implementation = ClientResponseDTO.class))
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
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientResponseDTO> getClientById(@Parameter(description = "ID du client") @PathVariable Long id) {
        return ResponseEntity.ok(clientService.getClientById(id));
    }

    @Operation(
        summary = "Récupérer tous les clients",
        description = "Retourne la liste complète des clients"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des clients récupérée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<ClientResponseDTO>> getAllClients() {
        return ResponseEntity.ok(clientService.getAllClients());
    }

    @Operation(
        summary = "Récupérer les clients par type",
        description = "Retourne la liste des clients (particuliers ou sociétés)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des clients récupérée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<ClientResponseDTO>> getClientsByType(@PathVariable TypeClient type) {
        return ResponseEntity.ok(clientService.getClientsByType(type));
    }

    @Operation(
        summary = "Rechercher des clients",
        description = "Recherche des clients par nom ou prénom"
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
    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<ClientResponseDTO>> searchClients(@RequestParam String term) {
        return ResponseEntity.ok(clientService.searchClients(term));
    }

    @Operation(
        summary = "Ajouter un rôle à un client",
        description = "Ajoute un rôle (ACQUEREUR, VENDEUR, LOCATAIRE, BAILLEUR)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Rôle ajouté avec succès",
            content = @Content(schema = @Schema(implementation = ClientResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Rôle déjà attribué"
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
    public ResponseEntity<ClientResponseDTO> addRole(
            @Parameter(description = "ID du client") @PathVariable Long clientId,
            @Valid @RequestBody ClientRoleDTO dto) {
        return ResponseEntity.ok(clientService.addRole(clientId, dto));
    }

    @Operation(
        summary = "Supprimer un rôle d'un client",
        description = "Supprime un rôle spécifique d'un client"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Rôle supprimé avec succès",
            content = @Content(schema = @Schema(implementation = ClientResponseDTO.class))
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
    @DeleteMapping("/{clientId}/roles/{role}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientResponseDTO> removeRole(
            @Parameter(description = "ID du client") @PathVariable Long clientId,
            @Parameter(description = "Rôle à supprimer") @PathVariable String role) {
        return ResponseEntity.ok(clientService.removeRole(clientId, role));
    }

    @Operation(
        summary = "Vérifier si un client peut être supprimé",
        description = "Vérifie si le client a des transactions actives"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Résultat de la vérification"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/{clientId}/can-delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Boolean> canDeleteClient(@Parameter(description = "ID du client") @PathVariable Long clientId) {
        return ResponseEntity.ok(clientService.canDeleteClient(clientId));
    }
}