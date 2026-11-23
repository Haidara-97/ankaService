package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class DTORequestDevis {
    @NotNull(message = "L'identifiant de la prestation est obligatoire")
    private Long prestationId;

    private String descriptionDevis;

    @NotNull(message = "Le montant total est obligatoire")
    @Positive(message = "Le montant total doit être positif")
    private Double montantTotal;

    @NotNull(message = "Veuillez préciser si une avance est obligatoire")
    private Boolean avanceObligatoire;

    @Positive(message = "Le montant de l'avance doit être positif")
    private Double montantAvance;

    @NotEmpty(message = "Le devis doit contenir au moins un élément")
    private List<DTORequestElementDevis> elements;
}
