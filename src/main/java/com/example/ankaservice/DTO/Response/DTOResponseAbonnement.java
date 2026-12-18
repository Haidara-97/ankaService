package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutAbonnement;

import java.time.LocalDateTime;

public class DTOResponseAbonnement {

    private Long idAbonnement;

    private LocalDateTime dateSouscription;

    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;

    private Integer dureeJours;

    private Double montantPaye;

    private StatutAbonnement statutAbonnement;

    private Boolean estRenouvellement;

    private Long idPrestataire;

    private Long idOffre;

    private String nomOffre;


    public Long getIdAbonnement() {
        return idAbonnement;
    }

    public void setIdAbonnement(Long idAbonnement) {
        this.idAbonnement = idAbonnement;
    }

    public LocalDateTime getDateSouscription() {
        return dateSouscription;
    }

    public void setDateSouscription(LocalDateTime dateSouscription) {
        this.dateSouscription = dateSouscription;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public Integer getDureeJours() {
        return dureeJours;
    }

    public void setDureeJours(Integer dureeJours) {
        this.dureeJours = dureeJours;
    }

    public Double getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(Double montantPaye) {
        this.montantPaye = montantPaye;
    }

    public StatutAbonnement getStatutAbonnement() {
        return statutAbonnement;
    }

    public void setStatutAbonnement(StatutAbonnement statutAbonnement) {
        this.statutAbonnement = statutAbonnement;
    }

    public Boolean getEstRenouvellement() {
        return estRenouvellement;
    }

    public void setEstRenouvellement(Boolean estRenouvellement) {
        this.estRenouvellement = estRenouvellement;
    }

    public Long getIdPrestataire() {
        return idPrestataire;
    }

    public void setIdPrestataire(Long idPrestataire) {
        this.idPrestataire = idPrestataire;
    }

    public Long getIdOffre() {
        return idOffre;
    }

    public void setIdOffre(Long idOffre) {
        this.idOffre = idOffre;
    }

    public String getNomOffre() {
        return nomOffre;
    }

    public void setNomOffre(String nomOffre) {
        this.nomOffre = nomOffre;
    }
}
