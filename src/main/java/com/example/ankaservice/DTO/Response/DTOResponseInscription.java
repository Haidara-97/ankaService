package com.example.ankaservice.DTO.Response;

public class DTOResponseInscription {

    private Long idUtilisateur;
    private String message;
    private boolean telephoneVerifie;

    // Les getters et setters


    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isTelephoneVerifie() {
        return telephoneVerifie;
    }

    public void setTelephoneVerifie(boolean telephoneVerifie) {
        this.telephoneVerifie = telephoneVerifie;
    }

    // Le constructeur

    public DTOResponseInscription(
            Long idUtilisateur,
            String message,
            boolean telephoneVerifie
    ) {
        this.idUtilisateur = idUtilisateur;
        this.message = message;
        this.telephoneVerifie = telephoneVerifie;
    }
}
