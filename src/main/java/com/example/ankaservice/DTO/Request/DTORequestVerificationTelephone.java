package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class DTORequestVerificationTelephone {

    @NotNull(message = "L'identifiant utilisateur est obligatoire")
    private Long idUtilisateur;

    @NotBlank(message = "Le code OTP est obligatoire")
    @Pattern(
            regexp = "\\d{6}",
            message = "Le code OTP doit contenir exactement 6 chiffres"
    )
    private String codeOTP;

    // Les getters et setters

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getCodeOTP() {
        return codeOTP;
    }

    public void setCodeOTP(String codeOTP) {
        this.codeOTP = codeOTP;
    }

}
