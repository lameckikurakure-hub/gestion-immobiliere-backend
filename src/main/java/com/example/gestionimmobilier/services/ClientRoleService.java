package com.example.gestionimmobilier.services;



import java.util.List;

import com.example.gestionimmobilier.dtos.ClientRoleDTO;

public interface ClientRoleService {
    
    ClientRoleDTO addRole(Long clientId, String role);
    void removeRole(Long clientId, String role);
    List<String> getRolesByClient(Long clientId);
    boolean hasRole(Long clientId, String role);
    List<Long> getClientIdsByRole(String role);
}