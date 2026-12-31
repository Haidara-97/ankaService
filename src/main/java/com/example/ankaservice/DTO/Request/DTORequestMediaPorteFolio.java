package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class DTORequestMediaPorteFolio {
    @NotNull
    @Positive(message = "L'identifiant du portfolio doit être positif.")
    private Long idPorteFolio;

    @NotNull
    @PositiveOrZero(message = "L'ordre doit être positif ou nul.")
    private Integer ordre;


    public @NotNull Long getIdPorteFolio() {
        return idPorteFolio;
    }

    public void setIdPorteFolio(@NotNull Long idPorteFolio) {
        this.idPorteFolio = idPorteFolio;
    }

    public @NotNull Integer getOrdre() {
        return ordre;
    }

    public void setOrdre(@NotNull Integer ordre) {
        this.ordre = ordre;
    }
}
