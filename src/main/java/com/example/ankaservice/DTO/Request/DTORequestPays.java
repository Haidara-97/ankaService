package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DTORequestPays {
    @NotBlank(message = "Le nom du pays est obligatoire")
    @Size(max = 100, message = "Le nom du pays ne doit pas dépasser 100 caractères")
    private String nomPays;

    public @NotBlank(message = "Le nom du pays est obligatoire") @Size(max = 100, message = "Le nom du pays ne doit pas dépasser 100 caractères") String getNomPays() {
        return nomPays;
    }

    public void setNomPays(@NotBlank(message = "Le nom du pays est obligatoire") @Size(max = 100, message = "Le nom du pays ne doit pas dépasser 100 caractères") String nomPays) {
        this.nomPays = nomPays;
    }
}
