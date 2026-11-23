package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutPorteFolio;

import java.time.LocalDateTime;
import java.util.List;

public class DTOResponsePorteFolioPrestataire {
    private Long idPorteFolio;
    private String title;
    private String description;
    private Integer nbresVues;
    private LocalDateTime dateSuppression;
    private StatutPorteFolio statutPorteFolio;

    private Long idPrestataire;

    private List<DTOResponseMediaPorteFolio> medias;
}
