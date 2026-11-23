package com.example.ankaservice.DTO.Response;

import java.time.LocalDateTime;

public class DTOResponseMessage {
    private Long idMessage;
    private String typeMessage;
    private String contenu;
    private LocalDateTime dateEnvoie;
    private Boolean estLu;
    private Long idSession;
}
