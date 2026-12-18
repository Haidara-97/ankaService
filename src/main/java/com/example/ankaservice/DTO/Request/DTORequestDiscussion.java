package com.example.ankaservice.DTO.Request;

import com.example.ankaservice.ENUM.StatutDiscussion;
import jakarta.validation.constraints.NotNull;

public class DTORequestDiscussion {
    @NotNull(message = "L'identifiant du prestataire est obligatoire")
    private Long idPrestataire;

    private StatutDiscussion statutDiscussion;

    @NotNull(message = "L'identifiant de l'utilisateur est obligatoire")
    private Long idUtilisateur;



    public @NotNull(message = "L'identifiant du prestataire est obligatoire") Long getIdPrestataire() {
        return idPrestataire;
    }

    public void setIdPrestataire(@NotNull(message = "L'identifiant du prestataire est obligatoire") Long idPrestataire) {
        this.idPrestataire = idPrestataire;
    }

    public StatutDiscussion getStatutDiscussion() {
        return statutDiscussion;
    }

    public void setStatutDiscussion(StatutDiscussion statutDiscussion) {
        this.statutDiscussion = statutDiscussion;
    }

    public @NotNull(message = "L'identifiant de l'utilisateur est obligatoire") Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(@NotNull(message = "L'identifiant de l'utilisateur est obligatoire") Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }
}
