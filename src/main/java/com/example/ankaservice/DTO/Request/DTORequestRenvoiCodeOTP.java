package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotNull;

public class DTORequestRenvoiCodeOTP {

    @NotNull(message = "L'identifiant de l'utilisateur est obligatoire.")
    private Long idUtilisateur;

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

}
