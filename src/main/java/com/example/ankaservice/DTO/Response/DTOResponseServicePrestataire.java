package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutServicePrestataire;

public class DTOResponseServicePrestataire {
    private Long idServicePrestataire;
    private Double montantDeBase;
    private StatutServicePrestataire statutServicePrestataire;

    private Long idService;
    private String nomService;

    private  Long idPrestataire;
    private String nomPrestataire;
    private String prenomPrestataire;
}
