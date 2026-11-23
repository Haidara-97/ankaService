package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;

public class DTORequestDiscussion {
    @NotNull(message = "L'identifiant du prestataire est obligatoire")
    private Long idPrestataire;
}
