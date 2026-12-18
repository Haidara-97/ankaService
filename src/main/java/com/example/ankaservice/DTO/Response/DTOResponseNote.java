package com.example.ankaservice.DTO.Response;

import java.time.LocalDateTime;

public class DTOResponseNote {
    private Long idNote;
    private Double pointDonne;
    private String commentaire;
    private LocalDateTime dateNotation;
    private Long idPrestation;
    private Long idClient;
    private String nomClient;
    private String prenomClient;


    public Long getIdNote() {
        return idNote;
    }

    public void setIdNote(Long idNote) {
        this.idNote = idNote;
    }

    public Double getPointDonne() {
        return pointDonne;
    }

    public void setPointDonne(Double pointDonne) {
        this.pointDonne = pointDonne;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public LocalDateTime getDateNotation() {
        return dateNotation;
    }

    public void setDateNotation(LocalDateTime dateNotation) {
        this.dateNotation = dateNotation;
    }

    public Long getIdPrestation() {
        return idPrestation;
    }

    public void setIdPrestation(Long idPrestation) {
        this.idPrestation = idPrestation;
    }

    public Long getIdClient() {
        return idClient;
    }

    public void setIdClient(Long idClient) {
        this.idClient = idClient;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getPrenomClient() {
        return prenomClient;
    }

    public void setPrenomClient(String prenomClient) {
        this.prenomClient = prenomClient;
    }
}
