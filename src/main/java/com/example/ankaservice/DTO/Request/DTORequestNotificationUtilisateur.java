package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;

public class DTORequestNotificationUtilisateur {
    @NotNull
    private Long idNotification;

    @NotNull
    private Long idUtilisateur;

    public @NotNull Long getIdNotification() {
        return idNotification;
    }

    public void setIdNotification(@NotNull Long idNotification) {
        this.idNotification = idNotification;
    }

    public @NotNull Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(@NotNull Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }
}
