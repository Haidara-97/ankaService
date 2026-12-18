package com.example.ankaservice.DTO.Request;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

public class DTORequestInscription {

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le numéro de téléphone est obligatoire")
    private String numeroTelephone;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères")
    private String motDePasse;

    private MultipartFile photoProfil;

    @Email(message = "L'adresse e-mail est invalide")
    private String email;

    @NotNull(message = "La ville est obligatoire")
    private Long idVille;

    @NotBlank(message = "Le pays est obligatoire")
    private String codePays;

    // Les getters et setters

    public @NotBlank(message = "Le prénom est obligatoire") String getPrenom() {
        return prenom;
    }

    public void setPrenom(@NotBlank(message = "Le prénom est obligatoire") String prenom) {
        this.prenom = prenom;
    }

    public @NotBlank(message = "Le nom est obligatoire") String getNom() {
        return nom;
    }

    public void setNom(@NotBlank(message = "Le nom est obligatoire") String nom) {
        this.nom = nom;
    }

    public @NotBlank(message = "Le numéro de téléphone est obligatoire") String getNumeroTelephone() {
        return numeroTelephone;
    }

    public void setNumeroTelephone(@NotBlank(message = "Le numéro de téléphone est obligatoire") String numeroTelephone) {
        this.numeroTelephone = numeroTelephone;
    }

    public @NotBlank(message = "Le mot de passe est obligatoire") @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères") String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(@NotBlank(message = "Le mot de passe est obligatoire") @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères") String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public MultipartFile getPhotoProfil() {
        return photoProfil;
    }

    public void setPhotoProfil(MultipartFile photoProfil) {
        this.photoProfil = photoProfil;
    }

    public @Email(message = "L'adresse e-mail est invalide") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "L'adresse e-mail est invalide") String email) {
        this.email = email;
    }

    public @NotNull(message = "La ville est obligatoire") Long getIdVille() {
        return idVille;
    }

    public void setIdVille(@NotNull(message = "La ville est obligatoire") Long idVille) {
        this.idVille = idVille;
    }

    public @NotBlank(message = "Le pays est obligatoire") String getCodePays() {
        return codePays;
    }

    public void setCodePays(@NotBlank(message = "Le pays est obligatoire") String codePays) {
        this.codePays = codePays;
    }
}
