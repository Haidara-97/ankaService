package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutServicePrestataire;

public class DTOResponseServicePrestataire {
    private Long idServicePrestataire;
    private Double montantDeBase;
    private StatutServicePrestataire statutServicePrestataire;

    private Long idService;
    private String nomService;

    private  Long idPrestataire;
    private String nomPrestataire;
    private String prenomPrestataire;

    public Long getIdServicePrestataire() {
        return idServicePrestataire;
    }

    public void setIdServicePrestataire(Long idServicePrestataire) {
        this.idServicePrestataire = idServicePrestataire;
    }

    public Double getMontantDeBase() {
        return montantDeBase;
    }

    public void setMontantDeBase(Double montantDeBase) {
        this.montantDeBase = montantDeBase;
    }

    public StatutServicePrestataire getStatutServicePrestataire() {
        return statutServicePrestataire;
    }

    public void setStatutServicePrestataire(StatutServicePrestataire statutServicePrestataire) {
        this.statutServicePrestataire = statutServicePrestataire;
    }

    public Long getIdService() {
        return idService;
    }

    public void setIdService(Long idService) {
        this.idService = idService;
    }

    public String getNomService() {
        return nomService;
    }

    public void setNomService(String nomService) {
        this.nomService = nomService;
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
}
