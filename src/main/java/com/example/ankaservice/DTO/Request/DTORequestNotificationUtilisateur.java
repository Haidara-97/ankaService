package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;

public class DTORequestNotificationUtilisateur {
    @NotNull
    private Long idNotification;

    @NotNull
    private Long idUtilisateur;
}
