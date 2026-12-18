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


    public Long getIdHistorique() {
        return idHistorique;
    }

    public void setIdHistorique(Long idHistorique) {
        this.idHistorique = idHistorique;
    }

    public StatutVerificationProfil getDecision() {
        return decision;
    }

    public void setDecision(StatutVerificationProfil decision) {
        this.decision = decision;
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }

    public LocalDateTime getDateVerification() {
        return dateVerification;
    }

    public void setDateVerification(LocalDateTime dateVerification) {
        this.dateVerification = dateVerification;
    }

    public Long getIdPrestataire() {
        return idPrestataire;
    }

    public void setIdPrestataire(Long idPrestataire) {
        this.idPrestataire = idPrestataire;
    }

    public Long getIdAdministrateur() {
        return idAdministrateur;
    }

    public void setIdAdministrateur(Long idAdministrateur) {
        this.idAdministrateur = idAdministrateur;
    }

    public String getNomAdministrateur() {
        return nomAdministrateur;
    }

    public void setNomAdministrateur(String nomAdministrateur) {
        this.nomAdministrateur = nomAdministrateur;
    }

    public String getPrenomAdministrateur() {
        return prenomAdministrateur;
    }

    public void setPrenomAdministrateur(String prenomAdministrateur) {
        this.prenomAdministrateur = prenomAdministrateur;
    }
}
