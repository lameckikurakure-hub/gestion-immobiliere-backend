package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.PaiementRequestDTO;
import com.example.gestionimmobilier.dtos.PaiementResponseDTO;
import com.example.gestionimmobilier.services.PaiementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@CrossOrigin(origins = "http://localhost:4200")
public class PaiementController {

    private final PaiementService paiementService;

    public PaiementController(PaiementService paiementService) {
        this.paiementService = paiementService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<PaiementResponseDTO> createPaiement(@Valid @RequestBody PaiementRequestDTO dto) {
        return new ResponseEntity<>(paiementService.createPaiement(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<PaiementResponseDTO> updatePaiement(
            @PathVariable Long id,
            @Valid @RequestBody PaiementRequestDTO dto) {
        return ResponseEntity.ok(paiementService.updatePaiement(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deletePaiement(@PathVariable Long id) {
        paiementService.deletePaiement(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<PaiementResponseDTO> getPaiementById(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.getPaiementById(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getAllPaiements() {
        return ResponseEntity.ok(paiementService.getAllPaiements());
    }

    @GetMapping("/vente/{venteId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getPaiementsByVente(@PathVariable Long venteId) {
        return ResponseEntity.ok(paiementService.getPaiementsByVente(venteId));
    }

    @GetMapping("/location/{locationId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getPaiementsByLocation(@PathVariable Long locationId) {
        return ResponseEntity.ok(paiementService.getPaiementsByLocation(locationId));
    }

    @GetMapping("/between-dates")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getPaiementsBetweenDates(
            @RequestParam LocalDate debut,
            @RequestParam LocalDate fin) {
        return ResponseEntity.ok(paiementService.getPaiementsBetweenDates(debut, fin));
    }

    @GetMapping("/du-jour")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getPaiementsDuJour() {
        return ResponseEntity.ok(paiementService.getPaiementsDuJour());
    }

    @GetMapping("/du-mois")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<PaiementResponseDTO>> getPaiementsDuMois() {
        return ResponseEntity.ok(paiementService.getPaiementsDuMois());
    }

    @GetMapping("/sum/vente/{venteId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Double> sumByVente(@PathVariable Long venteId) {
        return ResponseEntity.ok(paiementService.sumByVente(venteId));
    }

    @GetMapping("/sum/location/{locationId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Double> sumByLocation(@PathVariable Long locationId) {
        return ResponseEntity.ok(paiementService.sumByLocation(locationId));
    }
}