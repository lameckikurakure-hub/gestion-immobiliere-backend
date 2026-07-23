package com.example.gestionimmobilier.dtos;

import java.time.LocalDate;
import java.util.List;

public class ClientDashboardDTO {
    
    // Infos du client
    private Long clientId;
    private String nom;
    private String prenom;
    private String email;
    
    // Biens
    private Long totalBiensProprietaire;
    private Long totalBiensVendus;
    private Long totalBiensLoues;
    
    // Ventes (en tant qu'acquéreur)
    private Long totalVentesEnCours;
    private Long totalVentesFinalisees;
    private Double totalAcomptesVerses;
    private List<VenteSummaryDTO> ventesRecent;
    
    // Locations (en tant que locataire)
    private Long totalLocationsActives;
    private Long totalLocationsTerminees;
    private Double totalLoyersPayes;
    private Double totalLoyersImpayes;
    private List<LocationSummaryDTO> locationsRecent;
    
    // Paiements
    private List<PaiementSummaryDTO> paiementsRecent;
    
    // ===== GETTERS & SETTERS =====
    
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Long getTotalBiensProprietaire() { return totalBiensProprietaire; }
    public void setTotalBiensProprietaire(Long totalBiensProprietaire) { this.totalBiensProprietaire = totalBiensProprietaire; }
    
    public Long getTotalBiensVendus() { return totalBiensVendus; }
    public void setTotalBiensVendus(Long totalBiensVendus) { this.totalBiensVendus = totalBiensVendus; }
    
    public Long getTotalBiensLoues() { return totalBiensLoues; }
    public void setTotalBiensLoues(Long totalBiensLoues) { this.totalBiensLoues = totalBiensLoues; }
    
    public Long getTotalVentesEnCours() { return totalVentesEnCours; }
    public void setTotalVentesEnCours(Long totalVentesEnCours) { this.totalVentesEnCours = totalVentesEnCours; }
    
    public Long getTotalVentesFinalisees() { return totalVentesFinalisees; }
    public void setTotalVentesFinalisees(Long totalVentesFinalisees) { this.totalVentesFinalisees = totalVentesFinalisees; }
    
    public Double getTotalAcomptesVerses() { return totalAcomptesVerses; }
    public void setTotalAcomptesVerses(Double totalAcomptesVerses) { this.totalAcomptesVerses = totalAcomptesVerses; }
    
    public List<VenteSummaryDTO> getVentesRecent() { return ventesRecent; }
    public void setVentesRecent(List<VenteSummaryDTO> ventesRecent) { this.ventesRecent = ventesRecent; }
    
    public Long getTotalLocationsActives() { return totalLocationsActives; }
    public void setTotalLocationsActives(Long totalLocationsActives) { this.totalLocationsActives = totalLocationsActives; }
    
    public Long getTotalLocationsTerminees() { return totalLocationsTerminees; }
    public void setTotalLocationsTerminees(Long totalLocationsTerminees) { this.totalLocationsTerminees = totalLocationsTerminees; }
    
    public Double getTotalLoyersPayes() { return totalLoyersPayes; }
    public void setTotalLoyersPayes(Double totalLoyersPayes) { this.totalLoyersPayes = totalLoyersPayes; }
    
    public Double getTotalLoyersImpayes() { return totalLoyersImpayes; }
    public void setTotalLoyersImpayes(Double totalLoyersImpayes) { this.totalLoyersImpayes = totalLoyersImpayes; }
    
    public List<LocationSummaryDTO> getLocationsRecent() { return locationsRecent; }
    public void setLocationsRecent(List<LocationSummaryDTO> locationsRecent) { this.locationsRecent = locationsRecent; }
    
    public List<PaiementSummaryDTO> getPaiementsRecent() { return paiementsRecent; }
    public void setPaiementsRecent(List<PaiementSummaryDTO> paiementsRecent) { this.paiementsRecent = paiementsRecent; }
}