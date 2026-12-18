package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutDiscussion;

import java.time.LocalDateTime;

public class DTOResponseDiscussion {
    private Long idDiscussion;
    private StatutDiscussion statutDiscussion;
    private LocalDateTime dateCreationDiscussion;
    private Long idUtilisateur;
    private String nomUtilisateur;
    private String prenomUtilisateur;
    private Long idPrestataire;
    private String nomPrestataire;
    private String prenomPrestataire;
    private Long idSession;

    public Long getIdDiscussion() {
        return idDiscussion;
    }

    public void setIdDiscussion(Long idDiscussion) {
        this.idDiscussion = idDiscussion;
    }

    public StatutDiscussion getStatutDiscussion() {
        return statutDiscussion;
    }

    public void setStatutDiscussion(StatutDiscussion statutDiscussion) {
        this.statutDiscussion = statutDiscussion;
    }

    public LocalDateTime getDateCreationDiscussion() {
        return dateCreationDiscussion;
    }

    public void setDateCreationDiscussion(LocalDateTime dateCreationDiscussion) {
        this.dateCreationDiscussion = dateCreationDiscussion;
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

    public Long getIdPrestataire() {
        return idPrestataire;
    }

    public void setIdPrestataire(Long idPrestataire) {
        this.idPrestataire = idPrestataire;
    }

    public String getNomPrestataire() {
        return nomPrestataire;
    }

    public void setNomPrestataire(String nomPrestataire) {
        this.nomPrestataire = nomPrestataire;
    }

    public String getPrenomPrestataire() {
        return prenomPrestataire;
    }

    public void setPrenomPrestataire(String prenomPrestataire) {
        this.prenomPrestataire = prenomPrestataire;
    }

    public Long getIdSession() {
        return idSession;
    }

    public void setIdSession(Long idSession) {
        this.idSession = idSession;
    }
}
