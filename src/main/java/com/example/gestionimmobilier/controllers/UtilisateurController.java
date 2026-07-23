package com.example.gestionimmobilier.controllers;


import com.example.gestionimmobilier.dtos.RegisterRequestDTO;
import com.example.gestionimmobilier.dtos.UtilisateurResponseDTO;
import com.example.gestionimmobilier.entities.Role;
import com.example.gestionimmobilier.services.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@CrossOrigin(origins = "http://localhost:4200")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UtilisateurResponseDTO>> getAllUtilisateurs() {
        return ResponseEntity.ok(utilisateurService.getAllUtilisateurs());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<UtilisateurResponseDTO> getUtilisateurById(@PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.getUtilisateurById(id));
    }

    @GetMapping("/role/{role}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UtilisateurResponseDTO>> getUtilisateursByRole(@PathVariable Role role) {
        return ResponseEntity.ok(utilisateurService.getUtilisateursByRole(role));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<UtilisateurResponseDTO> updateUtilisateur(
            @PathVariable Long id,
            @Valid @RequestBody RegisterRequestDTO dto) {
        return ResponseEntity.ok(utilisateurService.updateUtilisateur(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUtilisateur(@PathVariable Long id) {
        utilisateurService.deleteUtilisateur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats/count-agents")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Long> countAgents() {
        return ResponseEntity.ok(utilisateurService.countAgents());
    }

    @GetMapping("/stats/count-admins")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Long> countAdmins() {
        return ResponseEntity.ok(utilisateurService.countAdmins());
    }
}