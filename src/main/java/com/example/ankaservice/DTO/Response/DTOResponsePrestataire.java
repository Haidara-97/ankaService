package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.DTO.Request.DTORequestServicePrestataire;
import com.example.ankaservice.ENUM.StatutVerificationProfil;
import com.example.ankaservice.ENUM.TypePieceIdentite;

import java.util.List;
import java.util.Set;

public class DTOResponsePrestataire {
    private Long idPrestataire;

    private String professionPrincipale;
    private String description;
    private Integer anneeExperience;
    private Boolean disponibilite;

    private TypePieceIdentite typePieceIdentite;
    private StatutVerificationProfil statutVerification;
    private String motifRejet;

    private Double noteMoyenne;

    private Long idUtilisateur;
    private String nomUtilisateur;
    private String prenomUtilisateur;
    private String photoProfil;

    private Set<DTORequestServicePrestataire> servicesProposes;
    private List<DTOResponseServicePrestataire> serviceZones;
}
