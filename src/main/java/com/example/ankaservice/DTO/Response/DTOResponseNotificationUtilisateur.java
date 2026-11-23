package com.example.ankaservice.DTO.Response;

import java.time.LocalDateTime;

public class DTOResponseNotificationUtilisateur {
    private Long idNotificationutilisateur;
    private Long idNotification;
    private String titreNotification;
    private String contenuNotification;
    private String typeNotification;
    private Long idUtilisateur;
    private LocalDateTime dateEnvoie;
    private Boolean estLu;
}
