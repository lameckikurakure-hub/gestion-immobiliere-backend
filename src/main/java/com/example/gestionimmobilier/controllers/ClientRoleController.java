package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.ClientRoleDTO;
import com.example.gestionimmobilier.services.ClientRoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client-roles")
@CrossOrigin(origins = "http://localhost:4200")
public class ClientRoleController {

    private final ClientRoleService clientRoleService;

    public ClientRoleController(ClientRoleService clientRoleService) {
        this.clientRoleService = clientRoleService;
    }

    /**
     * Ajouter un rôle à un client
     * Exemple de rôles : ACQUEREUR, VENDEUR, LOCATAIRE, BAILLEUR
     */
    @PostMapping("/{clientId}/roles")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientRoleDTO> addRole(
            @PathVariable Long clientId,
            @Valid @RequestBody ClientRoleDTO dto) {
        dto.setClientId(clientId);
        return new ResponseEntity<>(clientRoleService.addRole(clientId, dto.getRole()), HttpStatus.CREATED);
    }

    /**
     * Supprimer un rôle d'un client
     */
    @DeleteMapping("/{clientId}/roles/{role}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> removeRole(
            @PathVariable Long clientId,
            @PathVariable String role) {
        clientRoleService.removeRole(clientId, role);
        return ResponseEntity.noContent().build();
    }

    /**
     * Récupérer tous les rôles d'un client
     */
    @GetMapping("/{clientId}/roles")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<String>> getRolesByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(clientRoleService.getRolesByClient(clientId));
    }

    /**
     * Vérifier si un client a un rôle spécifique
     */
    @GetMapping("/{clientId}/roles/{role}/exists")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Boolean> hasRole(
            @PathVariable Long clientId,
            @PathVariable String role) {
        return ResponseEntity.ok(clientRoleService.hasRole(clientId, role));
    }

    /**
     * Récupérer tous les IDs des clients ayant un rôle spécifique
     */
    @GetMapping("/role/{role}/clients")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Long>> getClientIdsByRole(@PathVariable String role) {
        return ResponseEntity.ok(clientRoleService.getClientIdsByRole(role));
    }
}