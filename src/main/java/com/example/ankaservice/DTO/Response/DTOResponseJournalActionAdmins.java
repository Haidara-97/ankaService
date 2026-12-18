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


    public Long getIdJournal() {
        return idJournal;
    }

    public void setIdJournal(Long idJournal) {
        this.idJournal = idJournal;
    }

    public Long getIdAdministrateur() {
        return idAdministrateur;
    }

    public void setIdAdministrateur(Long idAdministrateur) {
        this.idAdministrateur = idAdministrateur;
    }

    public String getNomAdministrateur() {
        return nomAdministrateur;
    }

    public void setNomAdministrateur(String nomAdministrateur) {
        this.nomAdministrateur = nomAdministrateur;
    }

    public String getPrenomAdministrateur() {
        return prenomAdministrateur;
    }

    public void setPrenomAdministrateur(String prenomAdministrateur) {
        this.prenomAdministrateur = prenomAdministrateur;
    }

    public TypeAction getTypeAction() {
        return typeAction;
    }

    public void setTypeAction(TypeAction typeAction) {
        this.typeAction = typeAction;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEntiteConcernee() {
        return entiteConcernee;
    }

    public void setEntiteConcernee(String entiteConcernee) {
        this.entiteConcernee = entiteConcernee;
    }

    public Long getIdElementConcerne() {
        return idElementConcerne;
    }

    public void setIdElementConcerne(Long idElementConcerne) {
        this.idElementConcerne = idElementConcerne;
    }

    public String getAnciennesValeurs() {
        return anciennesValeurs;
    }

    public void setAnciennesValeurs(String anciennesValeurs) {
        this.anciennesValeurs = anciennesValeurs;
    }

    public String getNouvellesValeurs() {
        return nouvellesValeurs;
    }

    public void setNouvellesValeurs(String nouvellesValeurs) {
        this.nouvellesValeurs = nouvellesValeurs;
    }

    public LocalDateTime getDateAction() {
        return dateAction;
    }

    public void setDateAction(LocalDateTime dateAction) {
        this.dateAction = dateAction;
    }

    public String getAdresseI() {
        return adresseI;
    }

    public void setAdresseI(String adresseI) {
        this.adresseI = adresseI;
    }
}
