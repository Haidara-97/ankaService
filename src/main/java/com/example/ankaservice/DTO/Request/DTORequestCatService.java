package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DTORequestCatService {
    @NotBlank(message = "Le nom de la catégorie est obligatoire")
    @Size(max = 255, message = "Le nom ne doit pas dépasser 255 caractères")
    private String nomCategorie;

    private String descriptionCategirie;

    public @NotBlank(message = "Le nom de la catégorie est obligatoire") @Size(max = 255, message = "Le nom ne doit pas dépasser 255 caractères") String getNomCategorie() {
        return nomCategorie;
    }

    public void setNomCategorie(@NotBlank(message = "Le nom de la catégorie est obligatoire") @Size(max = 255, message = "Le nom ne doit pas dépasser 255 caractères") String nomCategorie) {
        this.nomCategorie = nomCategorie;
    }

    public String getDescriptionCategirie() {
        return descriptionCategirie;
    }

    public void setDescriptionCategirie(String descriptionCategirie) {
        this.descriptionCategirie = descriptionCategirie;
    }
}
