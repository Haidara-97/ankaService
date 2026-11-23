package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutRevision;

import java.time.LocalDateTime;

public class DTOResponseRevisionDevis {
    private Long idRevision;
    private Double ancienneValeur;
    private Double nouvelleValeur;
    private String revisionReason;
    private LocalDateTime dateRevision;
    private LocalDateTime dateDemandeRevision;
    private LocalDateTime dateTraitementRevision;
    private StatutRevision statutRevision;
    private Long idDevis;
    private Long idDemandeur;
    private String nomDemandeur;
    private String prenomDemandeur;
}
