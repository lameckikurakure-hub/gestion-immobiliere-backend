package com.example.gestionimmobilier.services;

import java.util.List;

import com.example.gestionimmobilier.dtos.ClientDashboardDTO;
import com.example.gestionimmobilier.dtos.ClientRequestDTO;
import com.example.gestionimmobilier.dtos.ClientResponseDTO;
import com.example.gestionimmobilier.dtos.ClientRoleDTO;
import com.example.gestionimmobilier.entities.Client;
import com.example.gestionimmobilier.entities.TypeClient;

public interface ClientService {
    
    ClientResponseDTO createClient(ClientRequestDTO dto);
    ClientResponseDTO updateClient(Long id, ClientRequestDTO dto);
    void deleteClient(Long id);
    ClientResponseDTO getClientById(Long id);
    List<ClientResponseDTO> getAllClients();
    List<ClientResponseDTO> getClientsByType(TypeClient typeClient);
    List<ClientResponseDTO> searchClients(String searchTerm);
    ClientResponseDTO addRole(Long clientId, ClientRoleDTO dto);
    ClientResponseDTO removeRole(Long clientId, String role);
    List<ClientResponseDTO> getClientsWithoutActiveTransactions();
    boolean canDeleteClient(Long clientId);
    Client findByEmail(String email);
    ClientDashboardDTO getClientDashboard(Long clientId);
    
    
}