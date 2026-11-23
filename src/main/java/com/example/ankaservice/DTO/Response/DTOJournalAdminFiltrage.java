package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.TypeAction;

import java.time.LocalDateTime;

public class DTOJournalAdminFiltrage {

    private Long idAdministrateur;

    private TypeAction typeAction;

    private String entiteConcernee;

    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;

}
