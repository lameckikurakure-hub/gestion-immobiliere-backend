package com.example.gestionimmobilier.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.gestionimmobilier.dtos.ClientDashboardDTO;
import com.example.gestionimmobilier.dtos.ClientRequestDTO;
import com.example.gestionimmobilier.dtos.ClientResponseDTO;
import com.example.gestionimmobilier.dtos.ClientRoleDTO;
import com.example.gestionimmobilier.dtos.LocationSummaryDTO;
import com.example.gestionimmobilier.dtos.PaiementSummaryDTO;
import com.example.gestionimmobilier.dtos.VenteSummaryDTO;
import com.example.gestionimmobilier.entities.Bien;
import com.example.gestionimmobilier.entities.Client;
import com.example.gestionimmobilier.entities.ClientRole;
import com.example.gestionimmobilier.entities.EcheancierLocation;
import com.example.gestionimmobilier.entities.Location;
import com.example.gestionimmobilier.entities.Paiement;
import com.example.gestionimmobilier.entities.StatutBien;
import com.example.gestionimmobilier.entities.StatutLocation;
import com.example.gestionimmobilier.entities.StatutVente;
import com.example.gestionimmobilier.entities.TypeClient;
import com.example.gestionimmobilier.entities.Vente;
import com.example.gestionimmobilier.exception.BusinessException;
import com.example.gestionimmobilier.exception.ResourceNotFoundException;
import com.example.gestionimmobilier.repositories.BienRepository;
import com.example.gestionimmobilier.repositories.ClientRepository;
import com.example.gestionimmobilier.repositories.ClientRoleRepository;
import com.example.gestionimmobilier.repositories.EcheancierLocationRepository;
import com.example.gestionimmobilier.repositories.LocationRepository;
import com.example.gestionimmobilier.repositories.PaiementRepository;
import com.example.gestionimmobilier.repositories.VenteRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {
    
    private final ClientRepository clientRepository;
    private final ClientRoleRepository clientRoleRepository;
    private final VenteRepository venteRepository;
    private final LocationRepository locationRepository;
    private final BienRepository bienRepository;           // ✅ AJOUTÉ
    private final PaiementRepository paiementRepository;   // ✅ AJOUTÉ
    private final EcheancierLocationRepository echeancierLocationRepository; // ✅ AJOUTÉ
    
    private final NotificationService notificationService;  // ✅ AJOUTÉ

    public ClientServiceImpl(ClientRepository clientRepository,
                             ClientRoleRepository clientRoleRepository,
                             VenteRepository venteRepository,
                             LocationRepository locationRepository,
                             BienRepository bienRepository,
                             PaiementRepository paiementRepository,
                             EcheancierLocationRepository echeancierLocationRepository,
                             NotificationService notificationService) {  // ✅ AJOUTÉ
        this.clientRepository = clientRepository;
        this.clientRoleRepository = clientRoleRepository;
        this.venteRepository = venteRepository;
        this.locationRepository = locationRepository;
        this.bienRepository = bienRepository;
        this.paiementRepository = paiementRepository;
        this.echeancierLocationRepository = echeancierLocationRepository;
        this.notificationService = notificationService;
    }
    
    
    @Override
    public ClientResponseDTO createClient(ClientRequestDTO dto) {
        if (dto.getEmail() != null && clientRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Un client avec cet email existe déjà !");
        }
        
        Client client = new Client();
        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setTelephone(dto.getTelephone());
        client.setEmail(dto.getEmail());
        client.setAdresse(dto.getAdresse());
        client.setTypeClient(dto.getTypeClient());
        client.setDateCreation(LocalDateTime.now());
        
        Client savedClient = clientRepository.save(client);
        notificationService.notifyNewClient(savedClient);
        return mapToResponseDTO(savedClient);
    }
    
    @Override
    public ClientResponseDTO updateClient(Long id, ClientRequestDTO dto) {
        Client client = clientRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'ID: " + id));
        
        if (dto.getNom() != null) {
            client.setNom(dto.getNom());
        }
        if (dto.getPrenom() != null) {
            client.setPrenom(dto.getPrenom());
        }
        if (dto.getTelephone() != null) {
            client.setTelephone(dto.getTelephone());
        }
        if (dto.getEmail() != null) {
            if (!dto.getEmail().equals(client.getEmail()) && clientRepository.existsByEmail(dto.getEmail())) {
                throw new BusinessException("Cet email est déjà utilisé par un autre client !");
            }
            client.setEmail(dto.getEmail());
        }
        if (dto.getAdresse() != null) {
            client.setAdresse(dto.getAdresse());
        }
        if (dto.getTypeClient() != null) {
            client.setTypeClient(dto.getTypeClient());
        }
        
        return mapToResponseDTO(clientRepository.save(client));
    }
    
    @Override
    public void deleteClient(Long id) {
        Client client = clientRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'ID: " + id));
        
        if (!canDeleteClient(id)) {
            throw new BusinessException("Impossible de supprimer ce client car il a des transactions actives (ventes ou locations en cours) !");
        }
        
        clientRoleRepository.deleteByClientId(id);
        clientRepository.delete(client);
    }
    
    @Override
    public ClientResponseDTO getClientById(Long id) {
        Client client = clientRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'ID: " + id));
        return mapToResponseDTO(client);
    }
    
    @Override
    public List<ClientResponseDTO> getAllClients() {
        return clientRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<ClientResponseDTO> getClientsByType(TypeClient typeClient) {
        return clientRepository.findByTypeClient(typeClient).stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<ClientResponseDTO> searchClients(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return getAllClients();
        }
        return clientRepository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(searchTerm, searchTerm)
            .stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public ClientResponseDTO addRole(Long clientId, ClientRoleDTO dto) {
        Client client = clientRepository.findById(clientId)
            .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'ID: " + clientId));
        
        if (clientRoleRepository.existsByClientIdAndRole(clientId, dto.getRole())) {
            throw new BusinessException("Ce rôle est déjà attribué à ce client !");
        }
        
        ClientRole clientRole = new ClientRole();
        clientRole.setClient(client);
        clientRole.setRole(dto.getRole());
        clientRoleRepository.save(clientRole);
        
        return mapToResponseDTO(client);
    }
    
    @Override
    public ClientResponseDTO removeRole(Long clientId, String role) {
        Client client = clientRepository.findById(clientId)
            .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'ID: " + clientId));
        
        List<ClientRole> roles = clientRoleRepository.findByClientId(clientId);
        roles.stream()
            .filter(r -> r.getRole().equals(role))
            .findFirst()
            .ifPresent(clientRoleRepository::delete);
        
        return mapToResponseDTO(client);
    }
    
    @Override
    public List<ClientResponseDTO> getClientsWithoutActiveTransactions() {
        return clientRepository.findClientsWithoutActiveTransactions().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public boolean canDeleteClient(Long clientId) {
        List<Vente> ventes = venteRepository.findByAcquereurId(clientId);
        boolean hasActiveVente = ventes.stream()
            .anyMatch(v -> v.getStatut() == StatutVente.OFFRE || 
                          v.getStatut() == StatutVente.COMPROMIS);
        
        List<Location> locations = locationRepository.findByLocataireId(clientId);
        boolean hasActiveLocation = locations.stream()
            .anyMatch(l -> l.getStatut() == StatutLocation.ACTIF);
        
        List<Location> locationsBailleur = locationRepository.findByBailleurId(clientId);
        boolean hasActiveLocationBailleur = locationsBailleur.stream()
            .anyMatch(l -> l.getStatut() == StatutLocation.ACTIF);
        
        return !(hasActiveVente || hasActiveLocation || hasActiveLocationBailleur);
    }
    
    // =============================================
    // ✅ DASHBOARD CLIENT
    // =============================================
    
    @Override
    public ClientDashboardDTO getClientDashboard(Long clientId) {
        // Vérifier que le client existe
        Client client = clientRepository.findById(clientId)
            .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec l'ID: " + clientId));
        
        ClientDashboardDTO dashboard = new ClientDashboardDTO();
        
        // ===== INFOS CLIENT =====
        dashboard.setClientId(client.getId());
        dashboard.setNom(client.getNom());
        dashboard.setPrenom(client.getPrenom());
        dashboard.setEmail(client.getEmail());
        
        // ===== BIENS (en tant que propriétaire) =====
        List<Bien> biensProprietaire = bienRepository.findByProprietaireId(clientId);
        dashboard.setTotalBiensProprietaire((long) biensProprietaire.size());
        
        long biensVendus = biensProprietaire.stream()
            .filter(b -> b.getStatut() == StatutBien.VENDU)
            .count();
        dashboard.setTotalBiensVendus(biensVendus);
        
        long biensLoues = biensProprietaire.stream()
            .filter(b -> b.getStatut() == StatutBien.LOUE)
            .count();
        dashboard.setTotalBiensLoues(biensLoues);
        
        // ===== VENTES (en tant qu'acquéreur) =====
        List<Vente> ventes = venteRepository.findByAcquereurId(clientId);
        
        long ventesEnCours = ventes.stream()
            .filter(v -> v.getStatut() == StatutVente.OFFRE || v.getStatut() == StatutVente.COMPROMIS)
            .count();
        dashboard.setTotalVentesEnCours(ventesEnCours);
        
        long ventesFinalisees = ventes.stream()
            .filter(v -> v.getStatut() == StatutVente.ACTE)
            .count();
        dashboard.setTotalVentesFinalisees(ventesFinalisees);
        
        // Total des acomptes versés
        List<Long> venteIds = ventes.stream()
            .filter(v -> v.getStatut() == StatutVente.ACTE)
            .map(Vente::getId)
            .collect(Collectors.toList());
        Double totalAcomptes = 0.0;
        for (Long id : venteIds) {
            Double sum = paiementRepository.sumByReferenceVenteId(id);
            if (sum != null) totalAcomptes += sum;
        }
        dashboard.setTotalAcomptesVerses(totalAcomptes);
        
        // Dernières ventes (5 dernières)
        List<VenteSummaryDTO> ventesRecent = ventes.stream()
            .sorted((v1, v2) -> v2.getDateOffre().compareTo(v1.getDateOffre()))
            .limit(5)
            .map(this::mapToVenteSummaryDTO)
            .collect(Collectors.toList());
        dashboard.setVentesRecent(ventesRecent);
        
        // ===== LOCATIONS (en tant que locataire) =====
        List<Location> locations = locationRepository.findByLocataireId(clientId);
        
        long locationsActives = locations.stream()
            .filter(l -> l.getStatut() == StatutLocation.ACTIF)
            .count();
        dashboard.setTotalLocationsActives(locationsActives);
        
        long locationsTerminees = locations.stream()
            .filter(l -> l.getStatut() == StatutLocation.TERMINE || l.getStatut() == StatutLocation.RESILIE)
            .count();
        dashboard.setTotalLocationsTerminees(locationsTerminees);
        
        // Total des loyers payés
        List<Long> locationIds = locations.stream()
            .map(Location::getId)
            .collect(Collectors.toList());
        Double totalLoyersPayes = 0.0;
        for (Long id : locationIds) {
            Double sum = paiementRepository.sumByReferenceLocationId(id);
            if (sum != null) totalLoyersPayes += sum;
        }
        dashboard.setTotalLoyersPayes(totalLoyersPayes);
        
        // Total des impayés
        Double totalImpayes = echeancierLocationRepository.findImpayesByLocataireId(clientId)
            .stream()
            .mapToDouble(EcheancierLocation::getMontantDu)
            .sum();
        dashboard.setTotalLoyersImpayes(totalImpayes);
        
        // Dernières locations (5 dernières)
        List<LocationSummaryDTO> locationsRecent = locations.stream()
            .sorted((l1, l2) -> l2.getDateCreation().compareTo(l1.getDateCreation()))
            .limit(5)
            .map(this::mapToLocationSummaryDTO)
            .collect(Collectors.toList());
        dashboard.setLocationsRecent(locationsRecent);
        
        // ===== DERNIERS PAIEMENTS =====
        List<Paiement> paiements = paiementRepository.findAll().stream()
            .filter(p -> (p.getReferenceVente() != null && p.getReferenceVente().getAcquereur().getId().equals(clientId)) ||
                         (p.getReferenceLocation() != null && p.getReferenceLocation().getLocataire().getId().equals(clientId)))
            .sorted((p1, p2) -> p2.getDatePaiement().compareTo(p1.getDatePaiement()))
            .limit(5)
            .collect(Collectors.toList());
        
        List<PaiementSummaryDTO> paiementsRecent = paiements.stream()
            .map(this::mapToPaiementSummaryDTO)
            .collect(Collectors.toList());
        dashboard.setPaiementsRecent(paiementsRecent);
        
        return dashboard;
    }

    // =============================================
    // ✅ MÉTHODES DE MAPPING POUR LE DASHBOARD
    // =============================================

    private VenteSummaryDTO mapToVenteSummaryDTO(Vente vente) {
        VenteSummaryDTO dto = new VenteSummaryDTO();
        dto.setVenteId(vente.getId());
        if (vente.getBien() != null) {
            dto.setBienReference(vente.getBien().getReference());
            dto.setBienAdresse(vente.getBien().getAdresse() + ", " + vente.getBien().getVille());
        }
        dto.setPrixFinal(vente.getPrixFinal());
        dto.setStatut(vente.getStatut());
        dto.setDateOffre(vente.getDateOffre());
        
        Double acompte = paiementRepository.sumByReferenceVenteId(vente.getId());
        dto.setAcompteVerse(acompte != null ? acompte : 0.0);
        
        return dto;
    }

    private LocationSummaryDTO mapToLocationSummaryDTO(Location location) {
        LocationSummaryDTO dto = new LocationSummaryDTO();
        dto.setLocationId(location.getId());
        if (location.getBien() != null) {
            dto.setBienReference(location.getBien().getReference());
            dto.setBienAdresse(location.getBien().getAdresse() + ", " + location.getBien().getVille());
        }
        dto.setLoyerMensuel(location.getLoyerMensuel());
        dto.setChargesMensuelles(location.getChargesMensuelles());
        dto.setDateDebut(location.getDateDebut());
        dto.setDateFin(location.getDateFin());
        dto.setStatut(location.getStatut());
        
        Double totalPaye = paiementRepository.sumByReferenceLocationId(location.getId());
        dto.setTotalPaye(totalPaye != null ? totalPaye : 0.0);
        
        Double totalImpaye = echeancierLocationRepository.findImpayesByLocationId(location.getId())
            .stream()
            .mapToDouble(EcheancierLocation::getMontantDu)
            .sum();
        dto.setTotalImpaye(totalImpaye);
        
        return dto;
    }

    private PaiementSummaryDTO mapToPaiementSummaryDTO(Paiement paiement) {
        PaiementSummaryDTO dto = new PaiementSummaryDTO();
        dto.setPaiementId(paiement.getId());
        dto.setMontant(paiement.getMontant());
        dto.setDatePaiement(paiement.getDatePaiement());
        dto.setModePaiement(paiement.getModePaiement());
        dto.setCommentaire(paiement.getCommentaire());
        
        if (paiement.getReferenceVente() != null) {
            dto.setTypePaiement("VENTE");
            dto.setReference(paiement.getReferenceVente().getBien().getReference());
        } else if (paiement.getReferenceLocation() != null) {
            dto.setTypePaiement("LOCATION");
            dto.setReference(paiement.getReferenceLocation().getBien().getReference());
        }
        
        return dto;
    }

    // =============================================
    // ✅ MÉTHODE DE MAPPING PRINCIPALE
    // =============================================
    
    private ClientResponseDTO mapToResponseDTO(Client client) {
        ClientResponseDTO dto = new ClientResponseDTO();
        dto.setId(client.getId());
        dto.setNom(client.getNom());
        dto.setPrenom(client.getPrenom());
        dto.setTelephone(client.getTelephone());
        dto.setEmail(client.getEmail());
        dto.setAdresse(client.getAdresse());
        dto.setTypeClient(client.getTypeClient());
        dto.setDateCreation(client.getDateCreation());
        
        List<ClientRole> roles = clientRoleRepository.findByClientId(client.getId());
        List<String> rolesStr = roles.stream()
            .map(ClientRole::getRole)
            .collect(Collectors.toList());
        dto.setRoles(rolesStr);
        
        return dto;
    }

	@Override
	public Client findByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}
}