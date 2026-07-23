package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.HistoriqueStatutRequestDTO;
import com.example.gestionimmobilier.dtos.HistoriqueStatutResponseDTO;
import com.example.gestionimmobilier.services.HistoriqueStatutBienService;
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
public class HistoriqueStatutBienController {

    private final HistoriqueStatutBienService historiqueStatutBienService;

    public HistoriqueStatutBienController(HistoriqueStatutBienService historiqueStatutBienService) {
        this.historiqueStatutBienService = historiqueStatutBienService;
    }

    /**
     * Enregistrer un changement de statut pour un bien
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<HistoriqueStatutResponseDTO> enregistrerChangement(
            @Valid @RequestBody HistoriqueStatutRequestDTO dto) {
        return new ResponseEntity<>(historiqueStatutBienService.enregistrerChangement(dto), HttpStatus.CREATED);
    }

    /**
     * Récupérer tout l'historique d'un bien
     */
    @GetMapping("/bien/{bienId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<HistoriqueStatutResponseDTO>> getHistoriqueByBien(@PathVariable Long bienId) {
        return ResponseEntity.ok(historiqueStatutBienService.getHistoriqueByBien(bienId));
    }

    /**
     * Récupérer le dernier statut d'un bien
     */
    @GetMapping("/bien/{bienId}/dernier")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<HistoriqueStatutResponseDTO> getDernierStatutByBien(@PathVariable Long bienId) {
        return ResponseEntity.ok(historiqueStatutBienService.getDernierStatutByBien(bienId));
    }

    /**
     * Récupérer les changements effectués par un utilisateur
     */
    @GetMapping("/utilisateur/{utilisateurId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<HistoriqueStatutResponseDTO>> getHistoriqueByUtilisateur(
            @PathVariable Long utilisateurId) {
        return ResponseEntity.ok(historiqueStatutBienService.getHistoriqueByUtilisateur(utilisateurId));
    }

    /**
     * Récupérer les changements entre deux dates
     */
    @GetMapping("/between-dates")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<HistoriqueStatutResponseDTO>> getHistoriqueBetweenDates(
            @RequestParam LocalDateTime debut,
            @RequestParam LocalDateTime fin) {
        return ResponseEntity.ok(historiqueStatutBienService.getHistoriqueBetweenDates(debut, fin));
    }

    /**
     * Compter le nombre de changements d'un bien
     */
    @GetMapping("/bien/{bienId}/count")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countChangementsByBien(@PathVariable Long bienId) {
        return ResponseEntity.ok(historiqueStatutBienService.countChangementsByBien(bienId));
    }
}