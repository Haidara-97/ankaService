package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DTORequestVille {
    @NotBlank(message = "Le nom de la ville est obligatoire")
    @Size(max = 100, message = "Le nom de la ville ne doit pas dépasser 100 caractères")
    private String nomVille;

    @NotNull(message = "Le pays est obligatoire")
    private Long idPays;


}
