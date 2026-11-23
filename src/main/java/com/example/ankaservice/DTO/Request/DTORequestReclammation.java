package com.example.ankaservice.DTO.Request;

import com.example.ankaservice.ENUM.TypeReclammation;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DTORequestReclammation {
    @NotBlank
    @Size(max = 5000)
    private String motifReclamation;

    @NotNull
    private TypeReclammation typeReclammation;

    @NotNull
    private Long idPrestation;
}
