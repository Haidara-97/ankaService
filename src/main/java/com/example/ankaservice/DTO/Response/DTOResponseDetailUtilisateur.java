package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.ModeActif;
import com.example.ankaservice.ENUM.StatutUtilisateur;

import java.util.Set;

public class DTOResponseDetailUtilisateur {

    private Long idUtilisateur;

    private String nomUtilisateur;
    private String prenomUtilisateur;

    private String email;
    private String numeroTelephone;

    private String photoProfil;

    private ModeActif modeActif;
    private StatutUtilisateur statutUtilisateur;

    private Boolean telephoneVerifie;

    private String nomVille;
    private String nomPays;
    private Set<String> roles;

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getPrenomUtilisateur() {
        return prenomUtilisateur;
    }

    public void setPrenomUtilisateur(String prenomUtilisateur) {
        this.prenomUtilisateur = prenomUtilisateur;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumeroTelephone() {
        return numeroTelephone;
    }

    public void setNumeroTelephone(String numeroTelephone) {
        this.numeroTelephone = numeroTelephone;
    }

    public String getPhotoProfil() {
        return photoProfil;
    }

    public void setPhotoProfil(String photoProfil) {
        this.photoProfil = photoProfil;
    }

    public ModeActif getModeActif() {
        return modeActif;
    }

    public void setModeActif(ModeActif modeActif) {
        this.modeActif = modeActif;
    }

    public StatutUtilisateur getStatutUtilisateur() {
        return statutUtilisateur;
    }

    public void setStatutUtilisateur(StatutUtilisateur statutUtilisateur) {
        this.statutUtilisateur = statutUtilisateur;
    }

    public Boolean getTelephoneVerifie() {
        return telephoneVerifie;
    }

    public void setTelephoneVerifie(Boolean telephoneVerifie) {
        this.telephoneVerifie = telephoneVerifie;
    }

    public String getNomVille() {
        return nomVille;
    }

    public void setNomVille(String nomVille) {
        this.nomVille = nomVille;
    }

    public String getNomPays() {
        return nomPays;
    }

    public void setNomPays(String nomPays) {
        this.nomPays = nomPays;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}
