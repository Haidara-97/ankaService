package com.example.ankaservice.DTO.Response;

import java.time.LocalDateTime;

public class DTOResponseNotificationUtilisateur {
    private Long idNotificationutilisateur;
    private Long idNotification;
    private String titreNotification;
    private String contenuNotification;
    private String typeNotification;
    private Long idUtilisateur;
    private LocalDateTime dateEnvoie;
    private Boolean estLu;

    public Long getIdNotificationutilisateur() {
        return idNotificationutilisateur;
    }

    public void setIdNotificationutilisateur(Long idNotificationutilisateur) {
        this.idNotificationutilisateur = idNotificationutilisateur;
    }

    public Long getIdNotification() {
        return idNotification;
    }

    public void setIdNotification(Long idNotification) {
        this.idNotification = idNotification;
    }

    public String getTitreNotification() {
        return titreNotification;
    }

    public void setTitreNotification(String titreNotification) {
        this.titreNotification = titreNotification;
    }

    public String getContenuNotification() {
        return contenuNotification;
    }

    public void setContenuNotification(String contenuNotification) {
        this.contenuNotification = contenuNotification;
    }

    public String getTypeNotification() {
        return typeNotification;
    }

    public void setTypeNotification(String typeNotification) {
        this.typeNotification = typeNotification;
    }

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public LocalDateTime getDateEnvoie() {
        return dateEnvoie;
    }

    public void setDateEnvoie(LocalDateTime dateEnvoie) {
        this.dateEnvoie = dateEnvoie;
    }

    public Boolean getEstLu() {
        return estLu;
    }

    public void setEstLu(Boolean estLu) {
        this.estLu = estLu;
    }
}
