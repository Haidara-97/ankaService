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


    public Long getIdPaiementAbonnement() {
        return idPaiementAbonnement;
    }

    public void setIdPaiementAbonnement(Long idPaiementAbonnement) {
        this.idPaiementAbonnement = idPaiementAbonnement;
    }

    public String getReferenceInterne() {
        return referenceInterne;
    }

    public void setReferenceInterne(String referenceInterne) {
        this.referenceInterne = referenceInterne;
    }

    public String getReferenceTransaction() {
        return referenceTransaction;
    }

    public void setReferenceTransaction(String referenceTransaction) {
        this.referenceTransaction = referenceTransaction;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public MoyenPaiement getMoyenPaiement() {
        return moyenPaiement;
    }

    public void setMoyenPaiement(MoyenPaiement moyenPaiement) {
        this.moyenPaiement = moyenPaiement;
    }

    public StatutPaiement getStatutPaiement() {
        return statutPaiement;
    }

    public void setStatutPaiement(StatutPaiement statutPaiement) {
        this.statutPaiement = statutPaiement;
    }

    public LocalDateTime getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDateTime datePaiement) {
        this.datePaiement = datePaiement;
    }

    public LocalDateTime getDateConfirmation() {
        return dateConfirmation;
    }

    public void setDateConfirmation(LocalDateTime dateConfirmation) {
        this.dateConfirmation = dateConfirmation;
    }

    public String getNumeroTelephone() {
        return numeroTelephone;
    }

    public void setNumeroTelephone(String numeroTelephone) {
        this.numeroTelephone = numeroTelephone;
    }

    public String getMotifEchec() {
        return motifEchec;
    }

    public void setMotifEchec(String motifEchec) {
        this.motifEchec = motifEchec;
    }

    public Long getIdAbonnement() {
        return idAbonnement;
    }

    public void setIdAbonnement(Long idAbonnement) {
        this.idAbonnement = idAbonnement;
    }
}
