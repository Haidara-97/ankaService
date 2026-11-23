package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DTORequestZoneService {
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nomZone;

    @NotNull(message = "La latitude est obligatoire")
    @DecimalMin(value = "-90.0")
    @DecimalMax(value = "90.0")
    private Double latitude;

    @NotNull(message = "La longitude est obligatoire")
    @DecimalMin(value = "-180.0")
    @DecimalMax(value = "180.0")
    private Double longitude;

    @NotNull(message = "Le rayon est obligatoire")
    @DecimalMin(value = "0.1",
            message = "Le rayon doit être supérieur à zéro")
    private Double rayonKm;

    @NotNull(message = "La ville est obligatoire")
    private Long idVille;
}
