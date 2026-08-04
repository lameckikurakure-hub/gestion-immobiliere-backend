package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.dtos.ClientDashboardDTO;
import com.example.gestionimmobilier.entities.Client;
import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.StatutLocation;
import com.example.gestionimmobilier.entities.StatutVente;
import com.example.gestionimmobilier.entities.TypeBien;
import com.example.gestionimmobilier.entities.Utilisateur;
import com.example.gestionimmobilier.services.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Tableau de bord", description = "Statistiques et indicateurs clés")
@SecurityRequirement(name = "BearerToken")
public class DashboardController {

    private final BienService bienService;
    private final VenteService venteService;
    private final LocationService locationService;
    private final ClientService clientService;
    private final PaiementService paiementService;
    private final UtilisateurService utilisateurService;
    private final EcheancierLocationService echeancierLocationService;

    public DashboardController(BienService bienService,
                               VenteService venteService,
                               LocationService locationService,
                               ClientService clientService,
                               PaiementService paiementService,
                               UtilisateurService utilisateurService,
                               EcheancierLocationService echeancierLocationService) {
        this.bienService = bienService;
        this.venteService = venteService;
        this.locationService = locationService;
        this.clientService = clientService;
        this.paiementService = paiementService;
        this.utilisateurService = utilisateurService;
        this.echeancierLocationService = echeancierLocationService;
    }

    @Operation(
        summary = "Statistiques globales",
        description = "Retourne les indicateurs clés pour le tableau de bord (Admin/Agent)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Statistiques récupérées avec succès"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/stats")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        // ===== BIENS =====
        stats.put("totalBiens", bienService.getAllBiens().size());
        stats.put("biensDisponibles", bienService.getBiensDisponibles().size());
        stats.put("biensVendus", bienService.countByStatut(StatutBien.VENDU));
        stats.put("biensLoues", bienService.countByStatut(StatutBien.LOUE));
        stats.put("biensEnOffre", bienService.countByStatut(StatutBien.EN_OFFRE));

        // ===== VENTES =====
        stats.put("ventesEnCours", venteService.countByStatut(StatutVente.OFFRE) + 
                                   venteService.countByStatut(StatutVente.COMPROMIS));
        stats.put("ventesTotal", venteService.getAllVentes().size());
        stats.put("ventesDuMois", venteService.getVentesDuMois().size());
        stats.put("ventesFinaliseesDuMois", venteService.countVentesFinaliseesDuMois());

        // ===== LOCATIONS =====
        stats.put("locationsActives", locationService.getLocationsActives().size());
        stats.put("locationsTotal", locationService.getAllLocations().size());
        stats.put("locationsTerminees", locationService.countByStatut(StatutLocation.TERMINE));
        stats.put("locationsAvecImpayes", locationService.getLocationsWithImpayes().size());

        // ===== IMPAYÉS =====
        stats.put("totalImpayes", echeancierLocationService.getAllImpayes().size());

        // ===== CLIENTS =====
        stats.put("totalClients", clientService.getAllClients().size());

        // ===== PAIEMENTS =====
        stats.put("paiementsDuMois", paiementService.getPaiementsDuMois().size());
        stats.put("paiementsDuJour", paiementService.getPaiementsDuJour().size());

        // ===== UTILISATEURS =====
        stats.put("totalAgents", utilisateurService.countAgents());
        stats.put("totalAdmins", utilisateurService.countAdmins());

        return ResponseEntity.ok(stats);
    }

    @Operation(
        summary = "Statistiques des ventes",
        description = "Retourne les statistiques détaillées des ventes"
    )
    @GetMapping("/stats/ventes")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Map<String, Object>> getVentesStats() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalVentes", venteService.getAllVentes().size());
        stats.put("offres", venteService.countByStatut(StatutVente.OFFRE));
        stats.put("compromis", venteService.countByStatut(StatutVente.COMPROMIS));
        stats.put("actes", venteService.countByStatut(StatutVente.ACTE));
        stats.put("ventesDuMois", venteService.getVentesDuMois().size());
        stats.put("ventesFinaliseesDuMois", venteService.countVentesFinaliseesDuMois());
        
        return ResponseEntity.ok(stats);
    }

    @Operation(
        summary = "Statistiques des locations",
        description = "Retourne les statistiques détaillées des locations"
    )
    @GetMapping("/stats/locations")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Map<String, Object>> getLocationsStats() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalLocations", locationService.getAllLocations().size());
        stats.put("actives", locationService.countByStatut(StatutLocation.ACTIF));
        stats.put("terminees", locationService.countByStatut(StatutLocation.TERMINE));
        stats.put("resiliees", locationService.countByStatut(StatutLocation.RESILIE));
        stats.put("locationsAvecImpayes", locationService.getLocationsWithImpayes().size());
        stats.put("locationsExpirantBientot", locationService.getLocationsExpirantBientot(30).size());
        
        return ResponseEntity.ok(stats);
    }

    @Operation(
        summary = "Statistiques des biens",
        description = "Retourne les statistiques détaillées des biens"
    )
    @GetMapping("/stats/biens")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Map<String, Object>> getBiensStats() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalBiens", bienService.getAllBiens().size());
        stats.put("disponibles", bienService.countByStatut(StatutBien.DISPONIBLE));
        stats.put("vendus", bienService.countByStatut(StatutBien.VENDU));
        stats.put("loues", bienService.countByStatut(StatutBien.LOUE));
        stats.put("enOffre", bienService.countByStatut(StatutBien.EN_OFFRE));
        
        return ResponseEntity.ok(stats);
    }

    @Operation(
        summary = "Statistiques des paiements",
        description = "Retourne les statistiques détaillées des paiements"
    )
    @GetMapping("/stats/paiements")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Map<String, Object>> getPaiementsStats() {
        Map<String, Object> stats = new HashMap<>();
        
        LocalDate debutMois = LocalDate.now().withDayOfMonth(1);
        LocalDate finMois = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
        
        stats.put("totalPaiements", paiementService.getAllPaiements().size());
        stats.put("paiementsDuMois", paiementService.getPaiementsDuMois().size());
        stats.put("paiementsDuJour", paiementService.getPaiementsDuJour().size());
        stats.put("totalImpayes", echeancierLocationService.getAllImpayes().size());
        
        double totalMontantMois = paiementService.getPaiementsBetweenDates(debutMois, finMois)
                .stream()
                .mapToDouble(p -> p.getMontant())
                .sum();
        stats.put("totalMontantMois", totalMontantMois);
        
        return ResponseEntity.ok(stats);
    }

    @Operation(
        summary = "Statistiques des biens par type",
        description = "Retourne le nombre de biens par type (MAISON, APPARTEMENT, etc.)"
    )
    @GetMapping("/stats/biens-par-type")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Map<String, Long>> getBiensParType() {
        Map<String, Long> stats = new HashMap<>();
        
        for (TypeBien type : TypeBien.values()) {
            stats.put(type.name(), bienService.countByType(type));
        }
        
        return ResponseEntity.ok(stats);
    }

    @Operation(
        summary = "Statistiques des biens par statut",
        description = "Retourne le nombre de biens par statut"
    )
    @GetMapping("/stats/biens-par-statut")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Map<String, Long>> getBiensParStatut() {
        Map<String, Long> stats = new HashMap<>();
        
        for (StatutBien statut : StatutBien.values()) {
            stats.put(statut.name(), bienService.countByStatut(statut));
        }
        
        return ResponseEntity.ok(stats);
    }

    @Operation(
        summary = "Statistiques des locations par statut",
        description = "Retourne le nombre de locations par statut"
    )
    @GetMapping("/stats/locations-par-statut")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Map<String, Long>> getLocationsParStatut() {
        Map<String, Long> stats = new HashMap<>();
        
        for (StatutLocation statut : StatutLocation.values()) {
            stats.put(statut.name(), locationService.countByStatut(statut));
        }
        
        return ResponseEntity.ok(stats);
    }

    @Operation(
        summary = "Statistiques des ventes par statut",
        description = "Retourne le nombre de ventes par statut"
    )
    @GetMapping("/stats/ventes-par-statut")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<Map<String, Long>> getVentesParStatut() {
        Map<String, Long> stats = new HashMap<>();
        
        for (StatutVente statut : StatutVente.values()) {
            stats.put(statut.name(), venteService.countByStatut(statut));
        }
        
        return ResponseEntity.ok(stats);
    }

    @Operation(
        summary = "Dashboard client spécifique",
        description = "Retourne le dashboard d'un client particulier (Admin/Agent uniquement)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Dashboard récupéré avec succès",
            content = @Content(schema = @Schema(implementation = ClientDashboardDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Client non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/client/{clientId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'AGENT')")
    public ResponseEntity<ClientDashboardDTO> getClientDashboard(
            @Parameter(description = "ID du client") @PathVariable Long clientId) {
        return ResponseEntity.ok(clientService.getClientDashboard(clientId));
    }

    @Operation(
        summary = "Dashboard du client connecté",
        description = "Retourne le dashboard du client actuellement authentifié"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Dashboard récupéré avec succès",
            content = @Content(schema = @Schema(implementation = ClientDashboardDTO.class))
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Client non trouvé"
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Non authentifié"
        )
    })
    @GetMapping("/client/me")
    @PreAuthorize("hasRole('ADMIN') OR hasRole('AGENT') OR hasRole('CLIENT')")
    public ResponseEntity<ClientDashboardDTO> getMyClientDashboard(Authentication authentication) {
        Utilisateur utilisateur = (Utilisateur) authentication.getPrincipal();
        Client client = clientService.findByEmail(utilisateur.getEmail());
        return ResponseEntity.ok(clientService.getClientDashboard(client.getId()));
    }
}