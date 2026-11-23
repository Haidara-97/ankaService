package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutRevision;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "RevisionDevis")
@Data

public class RevisionDevis {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idRevision")
        private Long idRevision;

        @Column(name = "ancienneValeur")
        private Double ancienneValeur;

        @Column(name = "nouvelleValeur")
        private Double nouvelleValeur;

        @Column(name = "motifRevision")
        private String revisionReason;

        @Column(name = "dateRevision")
        private LocalDateTime dateRevision;

        @Column(name = "dateDemande")
        private LocalDateTime dateDemandeRevision;

        @Column(name = "dateTraitement")
        private LocalDateTime dateTraitementRevision;

        @Column(name = "statutRevision")
        @Enumerated(EnumType.STRING)
        private StatutRevision statutRevision;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "idDemandeur", nullable = false)
        private Utilisateur demandeur;

        @ManyToOne
        @JoinColumn(name = "idDevis")
        private Devis devis;

        // Les getters et setters


        public Long getIdRevision() {
                return idRevision;
        }

        public void setIdRevision(Long idRevision) {
                this.idRevision = idRevision;
        }

        public Double getAncienneValeur() {
                return ancienneValeur;
        }

        public void setAncienneValeur(Double ancienneValeur) {
                this.ancienneValeur = ancienneValeur;
        }

        public Double getNouvelleValeur() {
                return nouvelleValeur;
        }

        public void setNouvelleValeur(Double nouvelleValeur) {
                this.nouvelleValeur = nouvelleValeur;
        }

        public String getRevisionReason() {
                return revisionReason;
        }

        public void setRevisionReason(String revisionReason) {
                this.revisionReason = revisionReason;
        }

        public LocalDateTime getDateRevision() {
                return dateRevision;
        }

        public void setDateRevision(LocalDateTime dateRevision) {
                this.dateRevision = dateRevision;
        }

        public LocalDateTime getDateDemandeRevision() {
                return dateDemandeRevision;
        }

        public void setDateDemandeRevision(LocalDateTime dateDemandeRevision) {
                this.dateDemandeRevision = dateDemandeRevision;
        }

        public LocalDateTime getDateTraitementRevision() {
                return dateTraitementRevision;
        }

        public void setDateTraitementRevision(LocalDateTime dateTraitementRevision) {
                this.dateTraitementRevision = dateTraitementRevision;
        }

        public StatutRevision getStatutRevision() {
                return statutRevision;
        }

        public void setStatutRevision(StatutRevision statutRevision) {
                this.statutRevision = statutRevision;
        }

        public Utilisateur getDemandeur() {
                return demandeur;
        }

        public void setDemandeur(Utilisateur demandeur) {
                this.demandeur = demandeur;
        }

        public Devis getDevis() {
                return devis;
        }

        public void setDevis(Devis devis) {
                this.devis = devis;
        }
}

