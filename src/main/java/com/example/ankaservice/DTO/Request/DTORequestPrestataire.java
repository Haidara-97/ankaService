package com.example.ankaservice.DTO.Request;

import com.example.ankaservice.ENUM.TypePieceIdentite;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;
import java.util.Set;

public class DTORequestPrestataire {
    private String description;

    @PositiveOrZero
    private Integer anneeExperience;

    @NotNull
    private Boolean disponibilite;

    @NotNull
    private TypePieceIdentite typePieceIdentite;

    private Set<DTORequestServicePrestataire> servicesProposes;

    private List<DTORequestZoneService> serviceZones;
}
