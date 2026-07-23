package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.ClientRequestDTO;
import com.example.gestionimmobilier.dtos.ClientResponseDTO;
import com.example.gestionimmobilier.dtos.ClientRoleDTO;
import com.example.gestionimmobilier.entities.TypeClient;
import com.example.gestionimmobilier.services.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "http://localhost:4200")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientResponseDTO> createClient(@Valid @RequestBody ClientRequestDTO dto) {
        return new ResponseEntity<>(clientService.createClient(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientResponseDTO> updateClient(
            @PathVariable Long id,
            @Valid @RequestBody ClientRequestDTO dto) {
        return ResponseEntity.ok(clientService.updateClient(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientResponseDTO> getClientById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.getClientById(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<ClientResponseDTO>> getAllClients() {
        return ResponseEntity.ok(clientService.getAllClients());
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<ClientResponseDTO>> getClientsByType(@PathVariable TypeClient type) {
        return ResponseEntity.ok(clientService.getClientsByType(type));
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<ClientResponseDTO>> searchClients(@RequestParam String term) {
        return ResponseEntity.ok(clientService.searchClients(term));
    }

    @PostMapping("/{clientId}/roles")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientResponseDTO> addRole(
            @PathVariable Long clientId,
            @Valid @RequestBody ClientRoleDTO dto) {
        return ResponseEntity.ok(clientService.addRole(clientId, dto));
    }

    @DeleteMapping("/{clientId}/roles/{role}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientResponseDTO> removeRole(
            @PathVariable Long clientId,
            @PathVariable String role) {
        return ResponseEntity.ok(clientService.removeRole(clientId, role));
    }

    @GetMapping("/without-transactions")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ClientResponseDTO>> getClientsWithoutActiveTransactions() {
        return ResponseEntity.ok(clientService.getClientsWithoutActiveTransactions());
    }

    @GetMapping("/{clientId}/can-delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Boolean> canDeleteClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(clientService.canDeleteClient(clientId));
    }
}