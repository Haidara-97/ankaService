package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class DTORequestServicePrestataire {
    @NotNull
    private Long idService;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private Double montantDeBase;

    public @NotNull Long getIdService() {
        return idService;
    }

    public void setIdService(@NotNull Long idService) {
        this.idService = idService;
    }

    public @NotNull @DecimalMin(value = "0.0", inclusive = false) Double getMontantDeBase() {
        return montantDeBase;
    }

    public void setMontantDeBase(@NotNull @DecimalMin(value = "0.0", inclusive = false) Double montantDeBase) {
        this.montantDeBase = montantDeBase;
    }
}
