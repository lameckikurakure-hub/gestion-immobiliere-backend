package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.DocumentRequestDTO;
import com.example.gestionimmobilier.dtos.DocumentResponseDTO;
import com.example.gestionimmobilier.entities.TypeDocument;
import com.example.gestionimmobilier.services.DocumentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "http://localhost:4200")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<DocumentResponseDTO> createDocument(@Valid @RequestBody DocumentRequestDTO dto) {
        return new ResponseEntity<>(documentService.createDocument(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<DocumentResponseDTO> updateDocument(
            @PathVariable Long id,
            @Valid @RequestBody DocumentRequestDTO dto) {
        return ResponseEntity.ok(documentService.updateDocument(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteDocument(@PathVariable Long id) {
        documentService.deleteDocument(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<DocumentResponseDTO> getDocumentById(@PathVariable Long id) {
        return ResponseEntity.ok(documentService.getDocumentById(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getAllDocuments() {
        return ResponseEntity.ok(documentService.getAllDocuments());
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getDocumentsByType(@PathVariable TypeDocument type) {
        return ResponseEntity.ok(documentService.getDocumentsByType(type));
    }

    @GetMapping("/bien/{bienId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getDocumentsByBien(@PathVariable Long bienId) {
        return ResponseEntity.ok(documentService.getDocumentsByBien(bienId));
    }

    @GetMapping("/vente/{venteId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getDocumentsByVente(@PathVariable Long venteId) {
        return ResponseEntity.ok(documentService.getDocumentsByVente(venteId));
    }

    @GetMapping("/location/{locationId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getDocumentsByLocation(@PathVariable Long locationId) {
        return ResponseEntity.ok(documentService.getDocumentsByLocation(locationId));
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> searchDocuments(@RequestParam String term) {
        return ResponseEntity.ok(documentService.searchDocuments(term));
    }

    @GetMapping("/stats/count-by-type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countByType(@PathVariable TypeDocument type) {
        return ResponseEntity.ok(documentService.countByType(type));
    }
}