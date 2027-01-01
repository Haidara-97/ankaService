package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DTORequestServicePropose {
    @NotBlank(message = "Le nom du service est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nomService;

    private String descriptionService;

    @NotNull(message = "La catégorie est obligatoire")
    private Long idCategorie;

    public @NotBlank(message = "Le nom du service est obligatoire") @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères") String getNomService() {
        return nomService;
    }

    public void setNomService(@NotBlank(message = "Le nom du service est obligatoire") @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères") String nomService) {
        this.nomService = nomService;
    }

    public String getDescriptionService() {
        return descriptionService;
    }

    public void setDescriptionService(String descriptionService) {
        this.descriptionService = descriptionService;
    }

    public @NotNull(message = "La catégorie est obligatoire") Long getIdCategorie() {
        return idCategorie;
    }

    public void setIdCategorie(@NotNull(message = "La catégorie est obligatoire") Long idCategorie) {
        this.idCategorie = idCategorie;
    }
}
