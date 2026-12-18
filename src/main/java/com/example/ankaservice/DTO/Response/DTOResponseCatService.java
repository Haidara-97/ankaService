package com.example.ankaservice.DTO.Response;

public class DTOResponseCatService {
    private Long idCatService;
    private String nomCategorie;
    private String descriptionCategorie;


    public Long getIdCatService() {
        return idCatService;
    }

    public void setIdCatService(Long idCatService) {
        this.idCatService = idCatService;
    }

    public String getNomCategorie() {
        return nomCategorie;
    }

    public void setNomCategorie(String nomCategorie) {
        this.nomCategorie = nomCategorie;
    }

    public String getDescriptionCategorie() {
        return descriptionCategorie;
    }

    public void setDescriptionCategorie(String descriptionCategorie) {
        this.descriptionCategorie = descriptionCategorie;
    }
}
