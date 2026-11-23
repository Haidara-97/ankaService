package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class DTORequestRevisionDevis {
    @NotNull(message = "La nouvelle valeur est obligatoire")
    @Positive(message = "La nouvelle valeur doit être positive")
    private Double nouvelleValeur;

    @NotBlank(message = "Le motif de révision est obligatoire")
    @Size(max = 1000, message = "Le motif ne doit pas dépasser 1000 caractères")
    private String revisionReason;

    @NotNull(message = "L'identifiant du devis est obligatoire")
    private Long idDevis;

}
