package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.TypeAction;

import java.time.LocalDateTime;

public class DTOResponseJournalActionAdmins {
    private Long idJournal;

    private Long idAdministrateur;
    private String nomAdministrateur;
    private String prenomAdministrateur;

    private TypeAction typeAction;
    private String description;

    private String entiteConcernee;
    private Long idElementConcerne;

    private String anciennesValeurs;
    private String nouvellesValeurs;

    private LocalDateTime dateAction;
    private String adresseI;
}
