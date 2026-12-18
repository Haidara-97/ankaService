package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;

public class DTORequestSessionDiscussion {
    @NotNull(message = "L'identifiant de la prestation est obligatoire")
    private Long idPrestation;

    @NotNull(message = "L'identifiant de la discussion est obligatoire")
    private Long idDiscussion;

    public @NotNull(message = "L'identifiant de la prestation est obligatoire") Long getIdPrestation() {
        return idPrestation;
    }

    public void setIdPrestation(@NotNull(message = "L'identifiant de la prestation est obligatoire") Long idPrestation) {
        this.idPrestation = idPrestation;
    }

    public @NotNull(message = "L'identifiant de la discussion est obligatoire") Long getIdDiscussion() {
        return idDiscussion;
    }

    public void setIdDiscussion(@NotNull(message = "L'identifiant de la discussion est obligatoire") Long idDiscussion) {
        this.idDiscussion = idDiscussion;
    }
}
