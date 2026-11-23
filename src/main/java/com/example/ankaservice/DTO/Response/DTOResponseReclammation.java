package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutReclammation;
import com.example.ankaservice.ENUM.TypeReclammation;

import java.time.LocalDateTime;

public class DTOResponseReclammation {
    private Long idReclamation;
    private String motifReclamation;
    private LocalDateTime dateEnvoie;
    private TypeReclammation typeReclammation;
    private StatutReclammation statutReclammation;
    private String decisionPrise;
    private LocalDateTime dateResolution;

    private Long idUtilisateur;
    private String nomUtilisateur;
    private String prenomUtilisateur;

    private Long idPrestation;
}
