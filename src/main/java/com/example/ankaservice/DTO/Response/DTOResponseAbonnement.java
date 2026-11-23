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
}
