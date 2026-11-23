package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;

public class DTORequestSessionDiscussion {
    @NotNull(message = "L'identifiant de la prestation est obligatoire")
    private Long idPrestation;

    @NotNull(message = "L'identifiant de la discussion est obligatoire")
    private Long idDiscussion;
}
