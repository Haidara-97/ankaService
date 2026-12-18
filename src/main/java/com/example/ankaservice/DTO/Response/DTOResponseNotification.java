package com.example.ankaservice.DTO.Response;

public class DTOResponseNotification {
    private Long idNotification;
    private String titreNotification;
    private String contenuNotification;
    private String typeNotification;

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
}
