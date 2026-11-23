package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutVerificationProfil;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "historique_verification_prestataire")
public class HistoriqueVerificationPrestataire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idHistorique")
    private Long idHistorique;

    @Enumerated(EnumType.STRING)
    @Column(name = "decision", nullable = false)
    private StatutVerificationProfil decision;

    @Column(name = "motifRejet", columnDefinition = "TEXT")
    private String motifRejet;

    @CreationTimestamp
    @Column(name = "dateVerification", nullable = false, updatable = false)
    private LocalDateTime dateVerification;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idPrestataire", nullable = false)
    private Prestataire prestataire;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idAdministrateur", nullable = false)
    private Utilisateur administrateur;

    // Les getters et setters


    public Long getIdHistorique() {
        return idHistorique;
    }

    public void setIdHistorique(Long idHistorique) {
        this.idHistorique = idHistorique;
    }

    public StatutVerificationProfil getDecision() {
        return decision;
    }

    public void setDecision(StatutVerificationProfil decision) {
        this.decision = decision;
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }

    public LocalDateTime getDateVerification() {
        return dateVerification;
    }

    public void setDateVerification(LocalDateTime dateVerification) {
        this.dateVerification = dateVerification;
    }

    public Prestataire getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(Prestataire prestataire) {
        this.prestataire = prestataire;
    }

    public Utilisateur getAdministrateur() {
        return administrateur;
    }

    public void setAdministrateur(Utilisateur administrateur) {
        this.administrateur = administrateur;
    }
}
