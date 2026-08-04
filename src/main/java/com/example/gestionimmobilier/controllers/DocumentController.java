package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.DocumentRequestDTO;
import com.example.gestionimmobilier.dtos.DocumentResponseDTO;
import com.example.gestionimmobilier.entities.EcheancierLocation;
import com.example.gestionimmobilier.entities.Location;
import com.example.gestionimmobilier.entities.TypeDocument;
import com.example.gestionimmobilier.entities.Vente;
import com.example.gestionimmobilier.repositories.EcheancierLocationRepository;
import com.example.gestionimmobilier.repositories.LocationRepository;
import com.example.gestionimmobilier.repositories.VenteRepository;
import com.example.gestionimmobilier.services.DocumentService;
import com.example.gestionimmobilier.services.PdfGenerationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Documents", description = "Gestion des documents (contrats, quittances, baux) + Génération PDF")
@SecurityRequirement(name = "BearerToken")
public class DocumentController {

    private final DocumentService documentService;
    private final PdfGenerationService pdfGenerationService;
    private final VenteRepository venteRepository;
    private final LocationRepository locationRepository;
    private final EcheancierLocationRepository echeancierLocationRepository;

    public DocumentController(DocumentService documentService,
                              PdfGenerationService pdfGenerationService,
                              VenteRepository venteRepository,
                              LocationRepository locationRepository,
                              EcheancierLocationRepository echeancierLocationRepository) {
        this.documentService = documentService;
        this.pdfGenerationService = pdfGenerationService;
        this.venteRepository = venteRepository;
        this.locationRepository = locationRepository;
        this.echeancierLocationRepository = echeancierLocationRepository;
    }

    @Operation(
        summary = "Créer un nouveau document",
        description = "Enregistre un document (contrat de vente, bail, quittance, état des lieux)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Document créé avec succès",
            content = @Content(schema = @Schema(implementation = DocumentResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<DocumentResponseDTO> createDocument(@Valid @RequestBody DocumentRequestDTO dto) {
        return new ResponseEntity<>(documentService.createDocument(dto), HttpStatus.CREATED);
    }

    @Operation(
        summary = "Mettre à jour un document",
        description = "Modifie les informations d'un document"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Document mis à jour avec succès",
            content = @Content(schema = @Schema(implementation = DocumentResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Document non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<DocumentResponseDTO> updateDocument(
            @Parameter(description = "ID du document") @PathVariable Long id,
            @Valid @RequestBody DocumentRequestDTO dto) {
        return ResponseEntity.ok(documentService.updateDocument(id, dto));
    }

    @Operation(
        summary = "Supprimer un document",
        description = "Supprime un document"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "204",
            description = "Document supprimé avec succès"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Document non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Void> deleteDocument(@Parameter(description = "ID du document") @PathVariable Long id) {
        documentService.deleteDocument(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Récupérer un document par son ID",
        description = "Retourne les détails d'un document spécifique"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Document trouvé",
            content = @Content(schema = @Schema(implementation = DocumentResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Document non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<DocumentResponseDTO> getDocumentById(@Parameter(description = "ID du document") @PathVariable Long id) {
        return ResponseEntity.ok(documentService.getDocumentById(id));
    }

    @Operation(
        summary = "Récupérer tous les documents",
        description = "Retourne la liste complète des documents"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des documents récupérée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getAllDocuments() {
        return ResponseEntity.ok(documentService.getAllDocuments());
    }

    @Operation(
        summary = "Récupérer les documents par type",
        description = "Filtre les documents par type (CONTRAT_VENTE, BAIL, QUITTANCE, ETAT_LIEUX)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des documents récupérée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getDocumentsByType(
            @Parameter(description = "Type de document") @PathVariable TypeDocument type) {
        return ResponseEntity.ok(documentService.getDocumentsByType(type));
    }

    @Operation(
        summary = "Documents par bien",
        description = "Retourne tous les documents liés à un bien"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des documents récupérée"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Bien non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/bien/{bienId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getDocumentsByBien(
            @Parameter(description = "ID du bien") @PathVariable Long bienId) {
        return ResponseEntity.ok(documentService.getDocumentsByBien(bienId));
    }

    @Operation(
        summary = "Documents par vente",
        description = "Retourne tous les documents liés à une vente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des documents récupérée"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Vente non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/vente/{venteId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getDocumentsByVente(
            @Parameter(description = "ID de la vente") @PathVariable Long venteId) {
        return ResponseEntity.ok(documentService.getDocumentsByVente(venteId));
    }

    @Operation(
        summary = "Documents par location",
        description = "Retourne tous les documents liés à une location"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Liste des documents récupérée"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Location non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/location/{locationId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<List<DocumentResponseDTO>> getDocumentsByLocation(
            @Parameter(description = "ID de la location") @PathVariable Long locationId) {
        return ResponseEntity.ok(documentService.getDocumentsByLocation(locationId));
    }

    @Operation(
        summary = "Rechercher des documents",
        description = "Recherche des documents par nom"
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
    public ResponseEntity<List<DocumentResponseDTO>> searchDocuments(
            @Parameter(description = "Terme de recherche") @RequestParam String term) {
        return ResponseEntity.ok(documentService.searchDocuments(term));
    }

    @Operation(
        summary = "Compter les documents par type",
        description = "Retourne le nombre de documents pour un type donné"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Nombre de documents"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/stats/count-by-type/{type}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Long> countByType(
            @Parameter(description = "Type de document") @PathVariable TypeDocument type) {
        return ResponseEntity.ok(documentService.countByType(type));
    }

    // =============================================
    // ✅ GÉNÉRATION DE PDF
    // =============================================

    @Operation(
        summary = "Générer un contrat de vente en PDF",
        description = "Génère un contrat de vente au format PDF à partir d'une vente existante"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "PDF généré avec succès"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Vente non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/vente/{venteId}/contrat-pdf")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<byte[]> generateContratVentePdf(
            @Parameter(description = "ID de la vente") @PathVariable Long venteId) {
        
        Vente vente = venteRepository.findById(venteId)
            .orElseThrow(() -> new RuntimeException("Vente non trouvée avec l'ID: " + venteId));
        
        byte[] pdfBytes = pdfGenerationService.generateContratVente(vente);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "contrat_vente_" + venteId + ".pdf");
        headers.setContentLength(pdfBytes.length);
        
        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }

    @Operation(
        summary = "Générer un bail de location en PDF",
        description = "Génère un bail de location au format PDF à partir d'une location existante"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "PDF généré avec succès"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Location non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/location/{locationId}/bail-pdf")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<byte[]> generateBailLocationPdf(
            @Parameter(description = "ID de la location") @PathVariable Long locationId) {
        
        Location location = locationRepository.findById(locationId)
            .orElseThrow(() -> new RuntimeException("Location non trouvée avec l'ID: " + locationId));
        
        byte[] pdfBytes = pdfGenerationService.generateBailLocation(location);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "bail_location_" + locationId + ".pdf");
        headers.setContentLength(pdfBytes.length);
        
        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }

    @Operation(
        summary = "Générer une quittance de loyer en PDF",
        description = "Génère une quittance de loyer au format PDF à partir d'une échéance"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "PDF généré avec succès"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Échéance non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/echeance/{echeanceId}/quittance-pdf")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<byte[]> generateQuittanceLoyerPdf(
            @Parameter(description = "ID de l'échéance") @PathVariable Long echeanceId) {
        
        EcheancierLocation echeance = echeancierLocationRepository.findById(echeanceId)
            .orElseThrow(() -> new RuntimeException("Échéance non trouvée avec l'ID: " + echeanceId));
        
        byte[] pdfBytes = pdfGenerationService.generateQuittanceLoyer(echeance);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "quittance_loyer_" + echeanceId + ".pdf");
        headers.setContentLength(pdfBytes.length);
        
        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }

    @Operation(
        summary = "Générer une quittance d'acompte pour vente en PDF",
        description = "Génère une quittance d'acompte au format PDF à partir d'une vente"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "PDF généré avec succès"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Vente non trouvée"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/vente/{venteId}/quittance-pdf")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<byte[]> generateQuittanceVentePdf(
            @Parameter(description = "ID de la vente") @PathVariable Long venteId) {
        
        Vente vente = venteRepository.findById(venteId)
            .orElseThrow(() -> new RuntimeException("Vente non trouvée avec l'ID: " + venteId));
        
        byte[] pdfBytes = pdfGenerationService.generateQuittanceVente(vente);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "quittance_vente_" + venteId + ".pdf");
        headers.setContentLength(pdfBytes.length);
        
        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }
}