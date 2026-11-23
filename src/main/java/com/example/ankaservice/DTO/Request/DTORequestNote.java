package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DTORequestNote {
    @NotNull(message = "La note est obligatoire")
    @DecimalMin(value = "1.0", message = "La note minimale est 1")
    @DecimalMax(value = "5.0", message = "La note maximale est 5")
    private Double pointDonne;

    @Size(max = 2000, message = "Le commentaire ne doit pas dépasser 2000 caractères")
    private String commentaire;

    @NotNull(message = "La prestation est obligatoire")
    private Long idPrestation;
}
