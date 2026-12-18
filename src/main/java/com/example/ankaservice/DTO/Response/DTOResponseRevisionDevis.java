package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutRevision;

import java.time.LocalDateTime;

public class DTOResponseRevisionDevis {
    private Long idRevision;
    private Double ancienneValeur;
    private Double nouvelleValeur;
    private String revisionReason;
    private LocalDateTime dateRevision;
    private LocalDateTime dateDemandeRevision;
    private LocalDateTime dateTraitementRevision;
    private StatutRevision statutRevision;
    private Long idDevis;
    private Long idDemandeur;
    private String nomDemandeur;
    private String prenomDemandeur;

    public Long getIdRevision() {
        return idRevision;
    }

    public void setIdRevision(Long idRevision) {
        this.idRevision = idRevision;
    }

    public Double getAncienneValeur() {
        return ancienneValeur;
    }

    public void setAncienneValeur(Double ancienneValeur) {
        this.ancienneValeur = ancienneValeur;
    }

    public Double getNouvelleValeur() {
        return nouvelleValeur;
    }

    public void setNouvelleValeur(Double nouvelleValeur) {
        this.nouvelleValeur = nouvelleValeur;
    }

    public String getRevisionReason() {
        return revisionReason;
    }

    public void setRevisionReason(String revisionReason) {
        this.revisionReason = revisionReason;
    }

    public LocalDateTime getDateRevision() {
        return dateRevision;
    }

    public void setDateRevision(LocalDateTime dateRevision) {
        this.dateRevision = dateRevision;
    }

    public LocalDateTime getDateDemandeRevision() {
        return dateDemandeRevision;
    }

    public void setDateDemandeRevision(LocalDateTime dateDemandeRevision) {
        this.dateDemandeRevision = dateDemandeRevision;
    }

    public LocalDateTime getDateTraitementRevision() {
        return dateTraitementRevision;
    }

    public void setDateTraitementRevision(LocalDateTime dateTraitementRevision) {
        this.dateTraitementRevision = dateTraitementRevision;
    }

    public StatutRevision getStatutRevision() {
        return statutRevision;
    }

    public void setStatutRevision(StatutRevision statutRevision) {
        this.statutRevision = statutRevision;
    }

    public Long getIdDevis() {
        return idDevis;
    }

    public void setIdDevis(Long idDevis) {
        this.idDevis = idDevis;
    }

    public Long getIdDemandeur() {
        return idDemandeur;
    }

    public void setIdDemandeur(Long idDemandeur) {
        this.idDemandeur = idDemandeur;
    }

    public String getNomDemandeur() {
        return nomDemandeur;
    }

    public void setNomDemandeur(String nomDemandeur) {
        this.nomDemandeur = nomDemandeur;
    }

    public String getPrenomDemandeur() {
        return prenomDemandeur;
    }

    public void setPrenomDemandeur(String prenomDemandeur) {
        this.prenomDemandeur = prenomDemandeur;
    }
}
