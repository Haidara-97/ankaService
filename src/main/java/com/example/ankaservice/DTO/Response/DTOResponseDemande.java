package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutDemande;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DTOResponseDemande {
    private Long idDemande;

    private String descriptionDemande;

    private Long utilisateurId;

    private Long serviceId;

    private Long prestataireId;

    private LocalDate dateRealisationSouhaite;

    private LocalDateTime dateEnvoie;

    private StatutDemande statutDemande;

    private Long prestationId;


    public Long getIdDemande() {
        return idDemande;
    }

    public void setIdDemande(Long idDemande) {
        this.idDemande = idDemande;
    }

    public String getDescriptionDemande() {
        return descriptionDemande;
    }

    public void setDescriptionDemande(String descriptionDemande) {
        this.descriptionDemande = descriptionDemande;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public LocalDate getDateRealisationSouhaite() {
        return dateRealisationSouhaite;
    }

    public void setDateRealisationSouhaite(LocalDate dateRealisationSouhaite) {
        this.dateRealisationSouhaite = dateRealisationSouhaite;
    }

    public LocalDateTime getDateEnvoie() {
        return dateEnvoie;
    }

    public void setDateEnvoie(LocalDateTime dateEnvoie) {
        this.dateEnvoie = dateEnvoie;
    }

    public StatutDemande getStatutDemande() {
        return statutDemande;
    }

    public void setStatutDemande(StatutDemande statutDemande) {
        this.statutDemande = statutDemande;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }
}
