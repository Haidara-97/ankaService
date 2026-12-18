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


    public @NotBlank(message = "Le type de message est obligatoire") String getTypeMessage() {
        return typeMessage;
    }

    public void setTypeMessage(@NotBlank(message = "Le type de message est obligatoire") String typeMessage) {
        this.typeMessage = typeMessage;
    }

    public @NotBlank(message = "Le contenu du message est obligatoire") @Size(max = 10000, message = "Le contenu ne doit pas dépasser 10000 caractères") String getContenu() {
        return contenu;
    }

    public void setContenu(@NotBlank(message = "Le contenu du message est obligatoire") @Size(max = 10000, message = "Le contenu ne doit pas dépasser 10000 caractères") String contenu) {
        this.contenu = contenu;
    }

    public @NotNull(message = "L'identifiant de la session est obligatoire") Long getIdSession() {
        return idSession;
    }

    public void setIdSession(@NotNull(message = "L'identifiant de la session est obligatoire") Long idSession) {
        this.idSession = idSession;
    }
}
