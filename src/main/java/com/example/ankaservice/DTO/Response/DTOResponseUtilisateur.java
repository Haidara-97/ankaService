package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.ModeActif;
import com.example.ankaservice.ENUM.StatutUtilisateur;

import java.time.LocalDateTime;
import java.util.Set;

public class DTOResponseUtilisateur {
    private Long idUtilisateur;

    private String prenom;
    private String nom;

    private  String genre;
    private String numeroTelephone;
    private String email;
    private String photoProfil;

    private LocalDateTime dateInscription;

    private StatutUtilisateur statutUtilisateur;

    private Set<String> roles;

    private ModeActif modeActif;

    private Long idVille;

}
