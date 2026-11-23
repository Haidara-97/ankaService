package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DTORequestService {
    @NotBlank(message = "Le nom du service est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String nomService;

    private String descriptionService;

    @NotNull(message = "La catégorie est obligatoire")
    private Long idCategorie;

}
