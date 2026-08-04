package com.example.gestionimmobilier.services;


import java.util.List;

import com.example.gestionimmobilier.dtos.DocumentRequestDTO;
import com.example.gestionimmobilier.dtos.DocumentResponseDTO;
import com.example.gestionimmobilier.entities.TypeDocument;

public interface DocumentService {
    
    DocumentResponseDTO createDocument(DocumentRequestDTO
    		dto);
    DocumentResponseDTO updateDocument(Long id, DocumentRequestDTO dto);
    void deleteDocument(Long id);
    DocumentResponseDTO getDocumentById(Long id);
    List<DocumentResponseDTO> getAllDocuments();
    List<DocumentResponseDTO> getDocumentsByType(TypeDocument type);
    List<DocumentResponseDTO> getDocumentsByBien(Long bienId);
    List<DocumentResponseDTO> getDocumentsByVente(Long venteId);
    List<DocumentResponseDTO> getDocumentsByLocation(Long locationId);
    List<DocumentResponseDTO> searchDocuments(String searchTerm);
    long countByType(TypeDocument type);
    
    
    
}