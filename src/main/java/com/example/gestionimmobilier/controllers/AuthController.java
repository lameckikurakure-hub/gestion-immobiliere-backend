package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.config.JwtUtils;
import com.example.gestionimmobilier.dtos.AuthResponseDTO;
import com.example.gestionimmobilier.dtos.LoginRequestDTO;
import com.example.gestionimmobilier.dtos.RegisterRequestDTO;
import com.example.gestionimmobilier.entities.Utilisateur;
import com.example.gestionimmobilier.services.UtilisateurService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Authentification", description = "Endpoints pour l'authentification et l'inscription")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UtilisateurService utilisateurService;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtUtils jwtUtils,
                          UtilisateurService utilisateurService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
        this.utilisateurService = utilisateurService;
    }

    @Operation(
        summary = "Authentifier un utilisateur",
        description = "Permet à un utilisateur de se connecter et d'obtenir un token JWT"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Connexion réussie - Token JWT généré",
            content = @Content(schema = @Schema(implementation = AuthResponseDTO.class))
        ),
        @ApiResponse(
            responseCode = "401",
            description = "Identifiants invalides - Email ou mot de passe incorrect"
        )
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> authenticateUser(@Valid @RequestBody LoginRequestDTO loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getMotDePasse()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        Utilisateur utilisateur = utilisateurService.findByEmail(loginRequest.getEmail());

        return ResponseEntity.ok(new AuthResponseDTO(
                jwt,
                utilisateur.getEmail(),
                utilisateur.getNom(),
                utilisateur.getRole().name()
        ));
    }

    @Operation(
        summary = "Inscrire un nouvel utilisateur",
        description = "Crée un nouveau compte utilisateur avec le rôle AGENT par défaut"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Inscription réussie",
            content = @Content(schema = @Schema(implementation = Utilisateur.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Données invalides - Email déjà utilisé ou champs manquants"
        )
    })
    @PostMapping("/register")
    public ResponseEntity<Utilisateur> registerUser(@Valid @RequestBody RegisterRequestDTO registerRequest) {
        Utilisateur utilisateur = utilisateurService.register(registerRequest);
        return new ResponseEntity<>(utilisateur, HttpStatus.CREATED);
    }

    @Operation(
        summary = "Créer un administrateur",
        description = "Permet de créer un compte administrateur (réservé aux admins existants)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Administrateur créé avec succès",
            content = @Content(schema = @Schema(implementation = Utilisateur.class))
        ),
        @ApiResponse(
            responseCode = "403",
            description = "Accès refusé - Seul un administrateur peut créer un autre admin"
        )
    })
    @PostMapping("/admin/register")
    public ResponseEntity<Utilisateur> registerAdmin(@Valid @RequestBody RegisterRequestDTO registerRequest) {
        Utilisateur admin = utilisateurService.createAdmin(registerRequest);
        return new ResponseEntity<>(admin, HttpStatus.CREATED);
    }
}