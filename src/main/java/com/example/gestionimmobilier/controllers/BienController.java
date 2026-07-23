package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.BienRequestDTO;
import com.example.gestionimmobilier.dtos.BienResponseDTO;
import com.example.gestionimmobilier.dtos.BienSearchDTO;
import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.TypeBien;
import com.example.gestionimmobilier.services.BienService;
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
public class BienController {

    private final BienService bienService;

    public BienController(BienService bienService) {
        this.bienService = bienService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<BienResponseDTO> createBien(@Valid @RequestBody BienRequestDTO dto) {
        return new ResponseEntity<>(bienService.createBien(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<BienResponseDTO> updateBien(
            @PathVariable Long id,
            @Valid @RequestBody BienRequestDTO dto) {
        return ResponseEntity.ok(bienService.updateBien(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteBien(@PathVariable Long id) {
        bienService.deleteBien(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<BienResponseDTO> getBienById(@PathVariable Long id) {
        return ResponseEntity.ok(bienService.getBienById(id));
    }

    @GetMapping("/reference/{reference}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<BienResponseDTO> getBienByReference(@PathVariable String reference) {
        return ResponseEntity.ok(bienService.getBienByReference(reference));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getAllBiens() {
        return ResponseEntity.ok(bienService.getAllBiens());
    }

    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getBiensByStatut(@PathVariable StatutBien statut) {
        return ResponseEntity.ok(bienService.getBiensByStatut(statut));
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getBiensByType(@PathVariable TypeBien type) {
        return ResponseEntity.ok(bienService.getBiensByType(type));
    }

    @GetMapping("/agent/{agentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getBiensByAgent(@PathVariable Long agentId) {
        return ResponseEntity.ok(bienService.getBiensByAgent(agentId));
    }

    @GetMapping("/proprietaire/{proprietaireId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getBiensByProprietaire(@PathVariable Long proprietaireId) {
        return ResponseEntity.ok(bienService.getBiensByProprietaire(proprietaireId));
    }

    @GetMapping("/disponibles")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getBiensDisponibles() {
        return ResponseEntity.ok(bienService.getBiensDisponibles());
    }

    @GetMapping("/a-vendre")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getBiensAVendre() {
        return ResponseEntity.ok(bienService.getBiensAVendre());
    }

    @GetMapping("/a-louer")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> getBiensALouer() {
        return ResponseEntity.ok(bienService.getBiensALouer());
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<BienResponseDTO>> searchBiens(@RequestBody BienSearchDTO searchDTO) {
        return ResponseEntity.ok(bienService.searchBiens(searchDTO));
    }

    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<BienResponseDTO> changerStatut(
            @PathVariable Long id,
            @RequestParam StatutBien nouveauStatut) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Long utilisateurId = ((com.example.gestionimmobilier.entities.Utilisateur) auth.getPrincipal()).getId();
        return ResponseEntity.ok(bienService.changerStatut(id, nouveauStatut, utilisateurId));
    }

    @GetMapping("/stats/count-by-statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countByStatut(@PathVariable StatutBien statut) {
        return ResponseEntity.ok(bienService.countByStatut(statut));
    }

    @GetMapping("/stats/count-by-type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countByType(@PathVariable TypeBien type) {
        return ResponseEntity.ok(bienService.countByType(type));
    }
}