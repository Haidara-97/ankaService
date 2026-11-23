package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutDevis;

import java.time.LocalDateTime;
import java.util.List;

public class DTOResponseDevis {
    private Long idDevis;

    private String descriptionDevis;

    private Double montantTotal;

    private LocalDateTime dateEnvoie;

    private Boolean avanceObligatoire;

    private Double montantAvance;

    private Integer version;

    private StatutDevis statutDevis;

    private Long prestationId;

    private List<DTOResponseElementDevis> elements;
}
