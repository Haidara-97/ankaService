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
}
