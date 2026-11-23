package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;

public class DTORequestMediaPorteFolio {
    @NotNull
    private Long idPorteFolio;

    @NotNull
    private Integer ordre;
}
