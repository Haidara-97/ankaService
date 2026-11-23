package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutVerificationProfil;

import java.time.LocalDateTime;

public class DTOResponseHistoriqueVerificationPrestataire {
    private Long idHistorique;
    private StatutVerificationProfil decision;
    private String motifRejet;
    private LocalDateTime dateVerification;

    private Long idPrestataire;

    private Long idAdministrateur;
    private String nomAdministrateur;
    private String prenomAdministrateur;
}
