package com.example.gestionimmobilier.controllers;

import com.example.gestionimmobilier.config.JwtUtils;
import com.example.gestionimmobilier.dtos.AuthResponseDTO;
import com.example.gestionimmobilier.dtos.LoginRequestDTO;
import com.example.gestionimmobilier.dtos.RegisterRequestDTO;
import com.example.gestionimmobilier.entities.Utilisateur;
import com.example.gestionimmobilier.services.UtilisateurService;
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

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO
    > authenticateUser(@Valid @RequestBody LoginRequestDTO loginRequest) {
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

    @PostMapping("/register")
    public ResponseEntity<Utilisateur> registerUser(@Valid @RequestBody RegisterRequestDTO registerRequest) {
        Utilisateur utilisateur = utilisateurService.register(registerRequest);
        return new ResponseEntity<>(utilisateur, HttpStatus.CREATED);
    }

    @PostMapping("/admin/register")
    public ResponseEntity<Utilisateur> registerAdmin(@Valid @RequestBody RegisterRequestDTO registerRequest) {
        Utilisateur admin = utilisateurService.createAdmin(registerRequest);
        return new ResponseEntity<>(admin, HttpStatus.CREATED);
    }
}