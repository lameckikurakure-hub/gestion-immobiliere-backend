package com.example.gestionimmobilier.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.DocumentRequestDTO;
import com.example.gestionimmobilier.dtos.DocumentResponseDTO;
import com.example.gestionimmobilier.entities.Bien;
import com.example.gestionimmobilier.entities.Document;
import com.example.gestionimmobilier.entities.Location;  // ✅ BON IMPORT
import com.example.gestionimmobilier.entities.TypeDocument;
import com.example.gestionimmobilier.entities.Vente;
import com.example.gestionimmobilier.exception.BusinessException;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.BienRepository;
import com.example.gestionimmobilier.repositories.DocumentRepository;
import com.example.gestionimmobilier.repositories.LocationRepository;
import com.example.gestionimmobilier.repositories.VenteRepository;

// ← SUPPRIMEZ : import java.lang.reflect.AccessFlag.Location;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DocumentServiceImpl implements DocumentService {
    
    private final DocumentRepository documentRepository;
    private final BienRepository bienRepository;
    private final VenteRepository venteRepository;
    private final LocationRepository locationRepository;
    
    public DocumentServiceImpl(DocumentRepository documentRepository,
                               BienRepository bienRepository,
                               VenteRepository venteRepository,
                               LocationRepository locationRepository) {
        this.documentRepository = documentRepository;
        this.bienRepository = bienRepository;
        this.venteRepository = venteRepository;
        this.locationRepository = locationRepository;
    }
    
    @Override
    public DocumentResponseDTO createDocument(DocumentRequestDTO dto) {
        Document document = new Document();
        document.setNom(dto.getNom());
        document.setTypeDocument(dto.getTypeDocument());
        document.setCheminFichier(dto.getCheminFichier());
        document.setDateCreation(LocalDateTime.now());
        
        // Associer au bien
        if (dto.getBienId() != null) {
            Bien bien = bienRepository.findById(dto.getBienId())
                .orElseThrow(() -> new ResourceNotFoundException("Bien non trouvé avec l'ID: " + dto.getBienId()));
            document.setBien(bien);
        }
        
        // Associer à la vente
        if (dto.getVenteId() != null) {
            Vente vente = venteRepository.findById(dto.getVenteId())
                .orElseThrow(() -> new ResourceNotFoundException("Vente non trouvée avec l'ID: " + dto.getVenteId()));
            document.setVente(vente);
        }
        
        // ✅ Associer à la location - CORRIGÉ
        if (dto.getLocationId() != null) {
            Location location = locationRepository.findById(dto.getLocationId())
                .orElseThrow(() -> new ResourceNotFoundException("Location non trouvée avec l'ID: " + dto.getLocationId()));
            document.setLocation(location);  // ✅ Plus d'erreur
        }
        
        // Vérifier qu'au moins une association existe
        if (document.getBien() == null && document.getVente() == null && document.getLocation() == null) {
            throw new BusinessException("Un document doit être associé à un bien, une vente ou une location !");
        }
        
        Document savedDocument = documentRepository.save(document);
        return mapToResponseDTO(savedDocument);
    }
    
    @Override
    public DocumentResponseDTO updateDocument(Long id, DocumentRequestDTO dto) {
        Document document = documentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Document non trouvé avec l'ID: " + id));
        
        if (dto.getNom() != null) {
            document.setNom(dto.getNom());
        }
        
        if (dto.getTypeDocument() != null) {
            document.setTypeDocument(dto.getTypeDocument());
        }
        
        if (dto.getCheminFichier() != null) {
            document.setCheminFichier(dto.getCheminFichier());
        }
        
        Document updatedDocument = documentRepository.save(document);
        return mapToResponseDTO(updatedDocument);
    }
    
    @Override
    public void deleteDocument(Long id) {
        Document document = documentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Document non trouvé avec l'ID: " + id));
        documentRepository.delete(document);
    }
    
    @Override
    public DocumentResponseDTO getDocumentById(Long id) {
        Document document = documentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Document non trouvé avec l'ID: " + id));
        return mapToResponseDTO(document);
    }
    
    @Override
    public List<DocumentResponseDTO> getAllDocuments() {
        return documentRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<DocumentResponseDTO> getDocumentsByType(TypeDocument type) {
        return documentRepository.findByTypeDocument(type).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<DocumentResponseDTO> getDocumentsByBien(Long bienId) {
        return documentRepository.findByBienId(bienId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<DocumentResponseDTO> getDocumentsByVente(Long venteId) {
        return documentRepository.findByVenteId(venteId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<DocumentResponseDTO> getDocumentsByLocation(Long locationId) {
        return documentRepository.findByLocationId(locationId).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<DocumentResponseDTO> searchDocuments(String searchTerm) {
        return documentRepository.findByNomContainingIgnoreCase(searchTerm).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public long countByType(TypeDocument type) {
        return documentRepository.countByTypeDocument(type);
    }
    
    // =============================================
    // MÉTHODE DE MAPPING
    // =============================================
    
    private DocumentResponseDTO mapToResponseDTO(Document document) {
        DocumentResponseDTO dto = new DocumentResponseDTO();
        dto.setId(document.getId());
        dto.setNom(document.getNom());
        dto.setTypeDocument(document.getTypeDocument());
        dto.setCheminFichier(document.getCheminFichier());
        dto.setDateCreation(document.getDateCreation());
        
        StringBuilder elementConcerne = new StringBuilder();
        if (document.getBien() != null) {
            elementConcerne.append("Bien: ").append(document.getBien().getReference());
        } else if (document.getVente() != null) {
            elementConcerne.append("Vente: ").append(document.getVente().getBien().getReference());
        } else if (document.getLocation() != null) {
            elementConcerne.append("Location: ").append(document.getLocation().getBien().getReference());
        }
        dto.setElementConcerne(elementConcerne.toString());
        
        return dto;
    }
}