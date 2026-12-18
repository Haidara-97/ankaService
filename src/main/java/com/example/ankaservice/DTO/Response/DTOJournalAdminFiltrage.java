package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.TypeAction;

import java.time.LocalDateTime;

public class DTOJournalAdminFiltrage {

    private Long idAdministrateur;

    private TypeAction typeAction;

    private String entiteConcernee;

    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;


    public Long getIdAdministrateur() {
        return idAdministrateur;
    }

    public void setIdAdministrateur(Long idAdministrateur) {
        this.idAdministrateur = idAdministrateur;
    }

    public TypeAction getTypeAction() {
        return typeAction;
    }

    public void setTypeAction(TypeAction typeAction) {
        this.typeAction = typeAction;
    }

    public String getEntiteConcernee() {
        return entiteConcernee;
    }

    public void setEntiteConcernee(String entiteConcernee) {
        this.entiteConcernee = entiteConcernee;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }
}
