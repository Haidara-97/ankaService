package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class DTORequestDemande {

    @NotBlank(message = "La description de votre besoin est obligatoire.")
    private String descriptionDemande;

    @NotNull(message = "L'identifiant du service est obligatoire")
    private Long serviceId;

    @NotNull(message = "L'identifiant du prestataire est obligatoire")
    private Long prestataireId;

    @NotNull(message = "La date souhaitée est obligatoire")
    private LocalDate dateRealisationSouhaite;

    public String getDescriptionDemande() {
        return descriptionDemande;
    }

    public void setDescriptionDemande(String descriptionDemande) {
        this.descriptionDemande = descriptionDemande;
    }

    public @NotNull(message = "L'identifiant du service est obligatoire") Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(@NotNull(message = "L'identifiant du service est obligatoire") Long serviceId) {
        this.serviceId = serviceId;
    }

    public @NotNull(message = "L'identifiant du prestataire est obligatoire") Long getPrestataireId() {
        return prestataireId;
    }

    public void setPrestataireId(@NotNull(message = "L'identifiant du prestataire est obligatoire") Long prestataireId) {
        this.prestataireId = prestataireId;
    }

    public @NotNull(message = "La date souhaitée est obligatoire") LocalDate getDateRealisationSouhaite() {
        return dateRealisationSouhaite;
    }

    public void setDateRealisationSouhaite(@NotNull(message = "La date souhaitée est obligatoire") LocalDate dateRealisationSouhaite) {
        this.dateRealisationSouhaite = dateRealisationSouhaite;
    }
}
