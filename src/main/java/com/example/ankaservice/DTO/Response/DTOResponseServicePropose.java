package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutServicePrestataire;
import com.example.ankaservice.ENUM.StatutServicePropose;

public class DTOResponseServicePropose {
    private Long idService;

    private String nomService;

    private String descriptionService;

    private Long idCategorie;

    private String nomCategorie;

    private StatutServicePropose statutServicePropose;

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

    public String getDescriptionService() {
        return descriptionService;
    }

    public void setDescriptionService(String descriptionService) {
        this.descriptionService = descriptionService;
    }

    public Long getIdCategorie() {
        return idCategorie;
    }

    public void setIdCategorie(Long idCategorie) {
        this.idCategorie = idCategorie;
    }

    public String getNomCategorie() {
        return nomCategorie;
    }

    public void setNomCategorie(String nomCategorie) {
        this.nomCategorie = nomCategorie;
    }

    public StatutServicePropose getStatutServicePropose() {
        return statutServicePropose;
    }

    public void setStatutServicePropose(StatutServicePropose statutServicePropose) {
        this.statutServicePropose = statutServicePropose;
    }
}
