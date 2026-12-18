package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;

public class DTORequestMediaPorteFolio {
    @NotNull
    private Long idPorteFolio;

    @NotNull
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
