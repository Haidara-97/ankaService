package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DTOREquestMessage {
    @NotBlank(message = "Le type de message est obligatoire")
    private String typeMessage;

    @NotBlank(message = "Le contenu du message est obligatoire")
    @Size(max = 10000, message = "Le contenu ne doit pas dépasser 10000 caractères")
    private String contenu;

    @NotNull(message = "L'identifiant de la session est obligatoire")
    private Long idSession;
}
