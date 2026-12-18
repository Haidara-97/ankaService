package com.example.ankaservice.DTO.Request;

import com.example.ankaservice.ENUM.TypePieceIdentite;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;
import java.util.Set;

public class DTORequestPrestataire {
    private String description;

    @PositiveOrZero
    private Integer anneeExperience;


    @NotNull
    private TypePieceIdentite typePieceIdentite;

    @NotEmpty
    @Valid
    private Set<DTORequestServicePrestataire> servicesProposes;

    @NotEmpty
    @Valid
    private List<DTORequestZoneService> serviceZones;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public @PositiveOrZero Integer getAnneeExperience() {
        return anneeExperience;
    }

    public void setAnneeExperience(@PositiveOrZero Integer anneeExperience) {
        this.anneeExperience = anneeExperience;
    }

    public @NotNull TypePieceIdentite getTypePieceIdentite() {
        return typePieceIdentite;
    }

    public void setTypePieceIdentite(@NotNull TypePieceIdentite typePieceIdentite) {
        this.typePieceIdentite = typePieceIdentite;
    }

    public @NotEmpty @Valid Set<DTORequestServicePrestataire> getServicesProposes() {
        return servicesProposes;
    }

    public void setServicesProposes(@NotEmpty @Valid Set<DTORequestServicePrestataire> servicesProposes) {
        this.servicesProposes = servicesProposes;
    }

    public @NotEmpty @Valid List<DTORequestZoneService> getServiceZones() {
        return serviceZones;
    }

    public void setServiceZones(@NotEmpty @Valid List<DTORequestZoneService> serviceZones) {
        this.serviceZones = serviceZones;
    }
}
