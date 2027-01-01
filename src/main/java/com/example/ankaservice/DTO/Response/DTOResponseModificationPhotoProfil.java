package com.example.ankaservice.DTO.Response;


import lombok.AllArgsConstructor;

@AllArgsConstructor
public class DTOResponseModificationPhotoProfil {

    private Long idUtilisateur;
    private String photoProfil;
    private String message;

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getPhotoProfil() {
        return photoProfil;
    }

    public void setPhotoProfil(String photoProfil) {
        this.photoProfil = photoProfil;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
