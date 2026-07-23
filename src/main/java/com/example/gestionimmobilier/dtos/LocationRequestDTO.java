package com.example.gestionimmobilier.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public class LocationRequestDTO {
    
    @NotNull(message = "L'ID du bien est obligatoire")
    private Long bienId;
    
    @NotNull(message = "L'ID du locataire est obligatoire")
    private Long locataireId;
    
    @NotNull(message = "L'ID du bailleur est obligatoire")
    private Long bailleurId;
    
    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;
    
    private LocalDate dateFin;
    
    @NotNull(message = "La durée en mois est obligatoire")
    @Positive(message = "La durée doit être positive")
    private Integer dureeMois;
    
    @NotNull(message = "Le loyer mensuel est obligatoire")
    @Positive(message = "Le loyer doit être positif")
    private Double loyerMensuel;
    
    private Double chargesMensuelles;
    
    @NotNull(message = "Le dépôt de garantie est obligatoire")
    @Positive(message = "Le dépôt de garantie doit être positif")
    private Double depotGarantie;
    
    // Constructeurs
    public LocationRequestDTO() {}
    
    // Getters et Setters
    public Long getBienId() {
        return bienId;
    }
    
    public void setBienId(Long bienId) {
        this.bienId = bienId;
    }
    
    public Long getLocataireId() {
        return locataireId;
    }
    
    public void setLocataireId(Long locataireId) {
        this.locataireId = locataireId;
    }
    
    public Long getBailleurId() {
        return bailleurId;
    }
    
    public void setBailleurId(Long bailleurId) {
        this.bailleurId = bailleurId;
    }
    
    public LocalDate getDateDebut() {
        return dateDebut;
    }
    
    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }
    
    public LocalDate getDateFin() {
        return dateFin;
    }
    
    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }
    
    public Integer getDureeMois() {
        return dureeMois;
    }
    
    public void setDureeMois(Integer dureeMois) {
        this.dureeMois = dureeMois;
    }
    
    public Double getLoyerMensuel() {
        return loyerMensuel;
    }
    
    public void setLoyerMensuel(Double loyerMensuel) {
        this.loyerMensuel = loyerMensuel;
    }
    
    public Double getChargesMensuelles() {
        return chargesMensuelles;
    }
    
    public void setChargesMensuelles(Double chargesMensuelles) {
        this.chargesMensuelles = chargesMensuelles;
    }
    
    public Double getDepotGarantie() {
        return depotGarantie;
    }
    
    public void setDepotGarantie(Double depotGarantie) {
        this.depotGarantie = depotGarantie;
    }
}