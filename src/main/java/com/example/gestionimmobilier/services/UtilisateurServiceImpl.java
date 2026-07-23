package com.example.gestionimmobilier.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.RegisterRequestDTO;
import com.example.gestionimmobilier.dtos.UtilisateurResponseDTO;
import com.example.gestionimmobilier.entities.Role;
import com.example.gestionimmobilier.entities.Utilisateur;
import com.example.gestionimmobilier.exception.BusinessException;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.UtilisateurRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UtilisateurServiceImpl implements UtilisateurService {
    
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    
    public UtilisateurServiceImpl(UtilisateurRepository utilisateurRepository, 
                                  PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    @Override
    public Utilisateur register(RegisterRequestDTO dto) {
        if (emailExists(dto.getEmail())) {
            throw new BusinessException("Cet email est déjà utilisé !");
        }
        
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(dto.getNom());
        utilisateur.setEmail(dto.getEmail());
        utilisateur.setMotDePasse(passwordEncoder.encode(dto.getMotDePasse()));
        utilisateur.setRole(Role.AGENT); // Par défaut AGENT
        utilisateur.setDateCreation(LocalDateTime.now());
        
        return utilisateurRepository.save(utilisateur);
    }
    
    @Override
    public Utilisateur createAgent(RegisterRequestDTO dto) {
        if (emailExists(dto.getEmail())) {
            throw new BusinessException("Cet email est déjà utilisé !");
        }
        
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(dto.getNom());
        utilisateur.setEmail(dto.getEmail());
        utilisateur.setMotDePasse(passwordEncoder.encode(dto.getMotDePasse()));
        utilisateur.setRole(Role.AGENT);
        utilisateur.setDateCreation(LocalDateTime.now());
        
        return utilisateurRepository.save(utilisateur);
    }
    
    @Override
    public Utilisateur createAdmin(RegisterRequestDTO dto) {
        if (emailExists(dto.getEmail())) {
            throw new BusinessException("Cet email est déjà utilisé !");
        }
        
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(dto.getNom());
        utilisateur.setEmail(dto.getEmail());
        utilisateur.setMotDePasse(passwordEncoder.encode(dto.getMotDePasse()));
        utilisateur.setRole(Role.ADMIN);
        utilisateur.setDateCreation(LocalDateTime.now());
        
        return utilisateurRepository.save(utilisateur);
    }
    
    @Override
    public Utilisateur findByEmail(String email) {
        return utilisateurRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'email: " + email));
    }
    
    @Override
    public boolean emailExists(String email) {
        return utilisateurRepository.existsByEmail(email);
    }
    
    @Override
    public UtilisateurResponseDTO getUtilisateurById(Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'ID: " + id));
        return mapToResponseDTO(utilisateur);
    }
    
    @Override
    public List<UtilisateurResponseDTO> getAllUtilisateurs() {
        return utilisateurRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<UtilisateurResponseDTO> getUtilisateursByRole(Role role) {
        return utilisateurRepository.findByRole(role).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public UtilisateurResponseDTO updateUtilisateur(Long id, RegisterRequestDTO dto) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'ID: " + id));
        
        if (dto.getNom() != null && !dto.getNom().isEmpty()) {
            utilisateur.setNom(dto.getNom());
        }
        
        if (dto.getEmail() != null && !dto.getEmail().isEmpty()) {
            if (!dto.getEmail().equals(utilisateur.getEmail()) && emailExists(dto.getEmail())) {
                throw new BusinessException("Cet email est déjà utilisé !");
            }
            utilisateur.setEmail(dto.getEmail());
        }
        
        if (dto.getMotDePasse() != null && !dto.getMotDePasse().isEmpty()) {
            utilisateur.setMotDePasse(passwordEncoder.encode(dto.getMotDePasse()));
        }
        
        return mapToResponseDTO(utilisateurRepository.save(utilisateur));
    }
    
    @Override
    public void deleteUtilisateur(Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'ID: " + id));
        
        // Empêcher la suppression du dernier admin
        if (utilisateur.getRole() == Role.ADMIN && utilisateurRepository.countByRole(Role.ADMIN) <= 1) {
            throw new BusinessException("Impossible de supprimer le dernier administrateur !");
        }
        
        utilisateurRepository.delete(utilisateur);
    }
    
    @Override
    public long countAgents() {
        return utilisateurRepository.countByRole(Role.AGENT);
    }
    
    @Override
    public long countAdmins() {
        return utilisateurRepository.countByRole(Role.ADMIN);
    }
    
    // =============================================
    // MÉTHODE DE MAPPING
    // =============================================
    
    private UtilisateurResponseDTO mapToResponseDTO(Utilisateur utilisateur) {
        UtilisateurResponseDTO dto = new UtilisateurResponseDTO();
        dto.setId(utilisateur.getId());
        dto.setNom(utilisateur.getNom());
        dto.setEmail(utilisateur.getEmail());
        dto.setRole(utilisateur.getRole());
        dto.setDateCreation(utilisateur.getDateCreation());
        return dto;
    }
}