package com.example.gestionimmobilier.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.ClientRoleDTO;
import com.example.gestionimmobilier.entities.Client;
import com.example.gestionimmobilier.entities.ClientRole;
import com.example.gestionimmobilier.exception.BusinessException;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.ClientRepository;
import com.example.gestionimmobilier.repositories.ClientRoleRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ClientRoleServiceImpl implements ClientRoleService {
    
    private final ClientRoleRepository clientRoleRepository;
    private final ClientRepository clientRepository;
    
    public ClientRoleServiceImpl(ClientRoleRepository clientRoleRepository,
                                 ClientRepository clientRepository) {
        this.clientRoleRepository = clientRoleRepository;
        this.clientRepository = clientRepository;
    }
    
    @Override
    public ClientRoleDTO addRole(Long clientId, String role) {
        Client client = clientRepository.findById(clientId)
            .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'ID: " + clientId));
        
        // Vérifier si le rôle existe déjà
        if (clientRoleRepository.existsByClientIdAndRole(clientId, role)) {
            throw new BusinessException("Ce rôle est déjà attribué à ce client !");
        }
        
        ClientRole clientRole = new ClientRole();
        clientRole.setClient(client);
        clientRole.setRole(role);
        
        ClientRole savedRole = clientRoleRepository.save(clientRole);
        
        ClientRoleDTO dto = new ClientRoleDTO();
        dto.setClientId(savedRole.getClient().getId());
        dto.setRole(savedRole.getRole());
        return dto;
    }
    
    @Override
    public void removeRole(Long clientId, String role) {
        Client client = clientRepository.findById(clientId)
            .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'ID: " + clientId));
        
        List<ClientRole> roles = clientRoleRepository.findByClientId(clientId);
        roles.stream()
            .filter(r -> r.getRole().equals(role))
            .findFirst()
            .ifPresent(clientRoleRepository::delete);
    }
    
    @Override
    public List<String> getRolesByClient(Long clientId) {
        return clientRoleRepository.findByClientId(clientId).stream()
            .map(ClientRole::getRole)
            .collect(Collectors.toList());
    }
    
    @Override
    public boolean hasRole(Long clientId, String role) {
        return clientRoleRepository.existsByClientIdAndRole(clientId, role);
    }
    
    @Override
    public List<Long> getClientIdsByRole(String role) {
        return clientRoleRepository.findClientIdsByRole(role);
 
    }
}