package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.VenteRequestDTO;
import com.example.gestionimmobilier.dtos.VenteResponseDTO;
import com.example.gestionimmobilier.entities.StatutVente;
import com.example.gestionimmobilier.services.VenteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventes")
@CrossOrigin(origins = "http://localhost:4200")
public class VenteController {

    private final VenteService venteService;

    public VenteController(VenteService venteService) {
        this.venteService = venteService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<VenteResponseDTO> createVente(@Valid @RequestBody VenteRequestDTO dto) {
        return new ResponseEntity<>(venteService.createVente(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<VenteResponseDTO> updateVente(
            @PathVariable Long id,
            @Valid @RequestBody VenteRequestDTO dto) {
        return ResponseEntity.ok(venteService.updateVente(id, dto));
    }

    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<VenteResponseDTO> updateStatut(
            @PathVariable Long id,
            @RequestParam StatutVente statut) {
        return ResponseEntity.ok(venteService.updateStatut(id, statut));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteVente(@PathVariable Long id) {
        venteService.deleteVente(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<VenteResponseDTO> getVenteById(@PathVariable Long id) {
        return ResponseEntity.ok(venteService.getVenteById(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<VenteResponseDTO>> getAllVentes() {
        return ResponseEntity.ok(venteService.getAllVentes());
    }

    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<VenteResponseDTO>> getVentesByStatut(@PathVariable StatutVente statut) {
        return ResponseEntity.ok(venteService.getVentesByStatut(statut));
    }

    @GetMapping("/acquereur/{acquereurId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<VenteResponseDTO>> getVentesByAcquereur(@PathVariable Long acquereurId) {
        return ResponseEntity.ok(venteService.getVentesByAcquereur(acquereurId));
    }

    @GetMapping("/du-mois")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<VenteResponseDTO>> getVentesDuMois() {
        return ResponseEntity.ok(venteService.getVentesDuMois());
    }

    @GetMapping("/finalisees")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<VenteResponseDTO>> getVentesFinalisees() {
        return ResponseEntity.ok(venteService.getVentesFinalisees());
    }

    @GetMapping("/bien/{bienId}/disponible")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Boolean> isBienDisponible(@PathVariable Long bienId) {
        return ResponseEntity.ok(venteService.isBienDisponible(bienId));
    }

    @GetMapping("/bien/{bienId}/exists")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Boolean> existsByBienId(@PathVariable Long bienId) {
        return ResponseEntity.ok(venteService.existsByBienId(bienId));
    }

    @GetMapping("/stats/count-by-statut/{statut}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countByStatut(@PathVariable StatutVente statut) {
        return ResponseEntity.ok(venteService.countByStatut(statut));
    }

    @GetMapping("/stats/count-finalisees-du-mois")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countVentesFinaliseesDuMois() {
        return ResponseEntity.ok(venteService.countVentesFinaliseesDuMois());
    }
}