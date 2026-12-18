package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class DTORequestDevis {
    @NotNull(message = "L'identifiant de la prestation est obligatoire")
    private Long prestationId;

    private String descriptionDevis;

    @NotNull(message = "Le montant total est obligatoire")
    @Positive(message = "Le montant total doit être positif")
    private Double montantTotal;

    @NotNull(message = "Veuillez préciser si une avance est obligatoire")
    private Boolean avanceObligatoire;

    @Positive(message = "Le montant de l'avance doit être positif")
    private Double montantAvance;

    @NotEmpty(message = "Le devis doit contenir au moins un élément")
    private List<DTORequestElementDevis> elements;

    public @NotNull(message = "L'identifiant de la prestation est obligatoire") Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(@NotNull(message = "L'identifiant de la prestation est obligatoire") Long prestationId) {
        this.prestationId = prestationId;
    }

    public String getDescriptionDevis() {
        return descriptionDevis;
    }

    public void setDescriptionDevis(String descriptionDevis) {
        this.descriptionDevis = descriptionDevis;
    }

    public @NotNull(message = "Le montant total est obligatoire") @Positive(message = "Le montant total doit être positif") Double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(@NotNull(message = "Le montant total est obligatoire") @Positive(message = "Le montant total doit être positif") Double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public @NotNull(message = "Veuillez préciser si une avance est obligatoire") Boolean getAvanceObligatoire() {
        return avanceObligatoire;
    }

    public void setAvanceObligatoire(@NotNull(message = "Veuillez préciser si une avance est obligatoire") Boolean avanceObligatoire) {
        this.avanceObligatoire = avanceObligatoire;
    }

    public @Positive(message = "Le montant de l'avance doit être positif") Double getMontantAvance() {
        return montantAvance;
    }

    public void setMontantAvance(@Positive(message = "Le montant de l'avance doit être positif") Double montantAvance) {
        this.montantAvance = montantAvance;
    }

    public @NotEmpty(message = "Le devis doit contenir au moins un élément") List<DTORequestElementDevis> getElements() {
        return elements;
    }

    public void setElements(@NotEmpty(message = "Le devis doit contenir au moins un élément") List<DTORequestElementDevis> elements) {
        this.elements = elements;
    }
}
