package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class DTORequestElementDevis {
    @NotBlank(message = "La désignation est obligatoire")
    private String designationElement;

    @NotNull(message = "La quantité est obligatoire")
    @Positive(message = "La quantité doit être positive")
    private Integer quantite;

    @NotNull(message = "Le prix est obligatoire")
    @Positive(message = "Le prix doit être positif")
    private Double prixUnitaire;


    public @NotBlank(message = "La désignation est obligatoire") String getDesignationElement() {
        return designationElement;
    }

    public void setDesignationElement(@NotBlank(message = "La désignation est obligatoire") String designationElement) {
        this.designationElement = designationElement;
    }

    public @NotNull(message = "La quantité est obligatoire") @Positive(message = "La quantité doit être positive") Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(@NotNull(message = "La quantité est obligatoire") @Positive(message = "La quantité doit être positive") Integer quantite) {
        this.quantite = quantite;
    }

    public @NotNull(message = "Le prix est obligatoire") @Positive(message = "Le prix doit être positif") Double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(@NotNull(message = "Le prix est obligatoire") @Positive(message = "Le prix doit être positif") Double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }
}
