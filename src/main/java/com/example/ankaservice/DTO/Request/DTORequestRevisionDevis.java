package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class DTORequestRevisionDevis {
    @NotNull(message = "La nouvelle valeur est obligatoire")
    @Positive(message = "La nouvelle valeur doit être positive")
    private Double nouvelleValeur;

    @NotBlank(message = "Le motif de révision est obligatoire")
    @Size(max = 1000, message = "Le motif ne doit pas dépasser 1000 caractères")
    private String revisionReason;

    @NotNull(message = "L'identifiant du devis est obligatoire")
    private Long idDevis;


    public @NotNull(message = "La nouvelle valeur est obligatoire") @Positive(message = "La nouvelle valeur doit être positive") Double getNouvelleValeur() {
        return nouvelleValeur;
    }

    public void setNouvelleValeur(@NotNull(message = "La nouvelle valeur est obligatoire") @Positive(message = "La nouvelle valeur doit être positive") Double nouvelleValeur) {
        this.nouvelleValeur = nouvelleValeur;
    }

    public @NotBlank(message = "Le motif de révision est obligatoire") @Size(max = 1000, message = "Le motif ne doit pas dépasser 1000 caractères") String getRevisionReason() {
        return revisionReason;
    }

    public void setRevisionReason(@NotBlank(message = "Le motif de révision est obligatoire") @Size(max = 1000, message = "Le motif ne doit pas dépasser 1000 caractères") String revisionReason) {
        this.revisionReason = revisionReason;
    }

    public @NotNull(message = "L'identifiant du devis est obligatoire") Long getIdDevis() {
        return idDevis;
    }

    public void setIdDevis(@NotNull(message = "L'identifiant du devis est obligatoire") Long idDevis) {
        this.idDevis = idDevis;
    }
}
