package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class DTORequestDemande {
    private String descriptionDemande;

    @NotNull(message = "L'identifiant du service est obligatoire")
    private Long serviceId;

    @NotNull(message = "L'identifiant du prestataire est obligatoire")
    private Long prestataireId;

    @NotNull(message = "La date souhaitée est obligatoire")
    private LocalDate dateRealisationSouhaite;
}
