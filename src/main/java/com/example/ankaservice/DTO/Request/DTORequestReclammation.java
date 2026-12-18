package com.example.ankaservice.DTO.Request;

import com.example.ankaservice.ENUM.TypeReclammation;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DTORequestReclammation {
    @NotBlank
    @Size(max = 5000)
    private String motifReclamation;

    @NotNull
    private TypeReclammation typeReclammation;

    @NotNull
    private Long idPrestation;


    public @NotBlank @Size(max = 5000) String getMotifReclamation() {
        return motifReclamation;
    }

    public void setMotifReclamation(@NotBlank @Size(max = 5000) String motifReclamation) {
        this.motifReclamation = motifReclamation;
    }

    public @NotNull TypeReclammation getTypeReclammation() {
        return typeReclammation;
    }

    public void setTypeReclammation(@NotNull TypeReclammation typeReclammation) {
        this.typeReclammation = typeReclammation;
    }

    public @NotNull Long getIdPrestation() {
        return idPrestation;
    }

    public void setIdPrestation(@NotNull Long idPrestation) {
        this.idPrestation = idPrestation;
    }
}
