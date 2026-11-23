package com.example.ankaservice.DTO.Request;

import com.example.ankaservice.ENUM.StatutServicePrestataire;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class DTORequestServicePrestataire {
    @NotNull
    private Long idService;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private Double montantDeBase;

    @NotNull
    private StatutServicePrestataire statutServicePrestataire;
}
