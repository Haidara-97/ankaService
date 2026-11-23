package com.example.ankaservice.DTO.Request;

import com.example.ankaservice.ENUM.TypeNotification;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DTORequestNotification {
    @NotBlank
    @Size(max = 150)
    private String titreNotification;

    @NotBlank
    private String contenuNotification;

    @NotNull
    private TypeNotification typeNotification;

    //Les getters et setters


    public @NotBlank @Size(max = 150) String getTitreNotification() {
        return titreNotification;
    }

    public void setTitreNotification(@NotBlank @Size(max = 150) String titreNotification) {
        this.titreNotification = titreNotification;
    }

    public @NotBlank String getContenuNotification() {
        return contenuNotification;
    }

    public void setContenuNotification(@NotBlank String contenuNotification) {
        this.contenuNotification = contenuNotification;
    }

    public @NotNull TypeNotification getTypeNotification() {
        return typeNotification;
    }

    public void setTypeNotification(@NotNull TypeNotification typeNotification) {
        this.typeNotification = typeNotification;
    }
}
