package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutDiscussion;

import java.time.LocalDateTime;

public class DTOResponseDiscussion {
    private Long idDiscussion;
    private StatutDiscussion statutDiscussion;
    private LocalDateTime dateCreationDiscussion;
    private Long idUtilisateur;
    private String nomUtilisateur;
    private String prenomUtilisateur;
    private Long idPrestataire;
    private String nomPrestataire;
    private String prenomPrestataire;
    private Long idSession;
}
