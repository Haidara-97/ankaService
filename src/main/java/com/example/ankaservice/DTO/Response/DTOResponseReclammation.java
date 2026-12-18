package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutReclammation;
import com.example.ankaservice.ENUM.TypeReclammation;

import java.time.LocalDateTime;

public class DTOResponseReclammation {
    private Long idReclamation;
    private String motifReclamation;
    private LocalDateTime dateEnvoie;
    private TypeReclammation typeReclammation;
    private StatutReclammation statutReclammation;
    private String decisionPrise;
    private LocalDateTime dateResolution;

    private Long idUtilisateur;
    private String nomUtilisateur;
    private String prenomUtilisateur;

    private Long idPrestation;


    public Long getIdReclamation() {
        return idReclamation;
    }

    public void setIdReclamation(Long idReclamation) {
        this.idReclamation = idReclamation;
    }

    public String getMotifReclamation() {
        return motifReclamation;
    }

    public void setMotifReclamation(String motifReclamation) {
        this.motifReclamation = motifReclamation;
    }

    public LocalDateTime getDateEnvoie() {
        return dateEnvoie;
    }

    public void setDateEnvoie(LocalDateTime dateEnvoie) {
        this.dateEnvoie = dateEnvoie;
    }

    public TypeReclammation getTypeReclammation() {
        return typeReclammation;
    }

    public void setTypeReclammation(TypeReclammation typeReclammation) {
        this.typeReclammation = typeReclammation;
    }

    public StatutReclammation getStatutReclammation() {
        return statutReclammation;
    }

    public void setStatutReclammation(StatutReclammation statutReclammation) {
        this.statutReclammation = statutReclammation;
    }

    public String getDecisionPrise() {
        return decisionPrise;
    }

    public void setDecisionPrise(String decisionPrise) {
        this.decisionPrise = decisionPrise;
    }

    public LocalDateTime getDateResolution() {
        return dateResolution;
    }

    public void setDateResolution(LocalDateTime dateResolution) {
        this.dateResolution = dateResolution;
    }

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getPrenomUtilisateur() {
        return prenomUtilisateur;
    }

    public void setPrenomUtilisateur(String prenomUtilisateur) {
        this.prenomUtilisateur = prenomUtilisateur;
    }

    public Long getIdPrestation() {
        return idPrestation;
    }

    public void setIdPrestation(Long idPrestation) {
        this.idPrestation = idPrestation;
    }
}
