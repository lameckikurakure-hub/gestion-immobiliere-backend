package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.EcheancierRequestDTO;
import com.example.gestionimmobilier.dtos.EcheancierResponseDTO;
import com.example.gestionimmobilier.services.EcheancierLocationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/echeanciers")
@CrossOrigin(origins = "http://localhost:4200")
public class EcheancierController {

    private final EcheancierLocationService echeancierLocationService;

    public EcheancierController(EcheancierLocationService echeancierLocationService) {
        this.echeancierLocationService = echeancierLocationService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<EcheancierResponseDTO> createEcheance(@Valid @RequestBody EcheancierRequestDTO dto) {
        return new ResponseEntity<>(echeancierLocationService.createEcheance(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<EcheancierResponseDTO> updateEcheance(
            @PathVariable Long id,
            @Valid @RequestBody EcheancierRequestDTO dto) {
        return ResponseEntity.ok(echeancierLocationService.updateEcheance(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteEcheance(@PathVariable Long id) {
        echeancierLocationService.deleteEcheance(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<EcheancierResponseDTO> getEcheanceById(@PathVariable Long id) {
        return ResponseEntity.ok(echeancierLocationService.getEcheanceById(id));
    }

    @GetMapping("/location/{locationId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<EcheancierResponseDTO>> getEcheancesByLocation(@PathVariable Long locationId) {
        return ResponseEntity.ok(echeancierLocationService.getEcheancesByLocation(locationId));
    }

    @GetMapping("/location/{locationId}/impayes")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<EcheancierResponseDTO>> getImpayesByLocation(@PathVariable Long locationId) {
        return ResponseEntity.ok(echeancierLocationService.getImpayesByLocation(locationId));
    }

    @GetMapping("/impayes")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<EcheancierResponseDTO>> getAllImpayes() {
        return ResponseEntity.ok(echeancierLocationService.getAllImpayes());
    }

    @PatchMapping("/{id}/payer")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<EcheancierResponseDTO> marquerPayee(
            @PathVariable Long id,
            @RequestParam(required = false) LocalDate datePaiement) {
        return ResponseEntity.ok(echeancierLocationService.marquerPayee(id, datePaiement));
    }

    @GetMapping("/location/{locationId}/impayes/count")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countImpayesByLocation(@PathVariable Long locationId) {
        return ResponseEntity.ok(echeancierLocationService.countImpayesByLocation(locationId));
    }

    @GetMapping("/location/{locationId}/impayes/total")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Double> totalImpayesByLocation(@PathVariable Long locationId) {
        return ResponseEntity.ok(echeancierLocationService.totalImpayesByLocation(locationId));
    }
}