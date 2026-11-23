package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.MoyenPaiement;
import com.example.ankaservice.ENUM.StatutPaiement;

import java.time.LocalDateTime;

public class DTOResponsePaiementAbonnement {
    private Long idPaiementAbonnement;

    private String referenceInterne;

    private String referenceTransaction;

    private Double montant;

    private MoyenPaiement moyenPaiement;

    private StatutPaiement statutPaiement;

    private LocalDateTime datePaiement;

    private LocalDateTime dateConfirmation;

    private String numeroTelephone;

    private String motifEchec;

    private Long idAbonnement;
}
