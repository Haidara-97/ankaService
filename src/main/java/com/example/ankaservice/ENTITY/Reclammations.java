package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutReclammation;
import com.example.ankaservice.ENUM.TypeReclammation;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "Reclamation")
@Data

public class Reclammations {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idReclamation")
        private Long idReclammation;

        @Column(name = "motifReclamation", nullable = false, columnDefinition = "TEXT")
        private String motifReclamation;

        @Column(name = "dateEnvoie", nullable = false)
        private LocalDateTime dateEnvoie;

        @Enumerated(EnumType.STRING)
        @Column(name = "typeReclamation", nullable = false)
        private TypeReclammation typeReclammation;

        @Enumerated(EnumType.STRING)
        @Column(name = "statutReclamation", nullable = false)
        private StatutReclammation statutReclammation;

        @Column(name = "decisionPrise", columnDefinition = "TEXT")
        private String decisionPrise;

        @Column(name = "dateResolution")
        private LocalDateTime dateResolution;

        // Utilisateur qui a envoyé la réclamation
        @ManyToOne
        @JoinColumn(name = "idUtilisateur", nullable = false)
        private Utilisateur utilisateur;

        // Prestation concernée par la réclamation
        @ManyToOne
        @JoinColumn(name = "idPrestation", nullable = false)
        private Prestation prestation;

        public Long getIdReclammation() {return idReclammation;
        }
        public void setIdReclammation(Long idReclammation) {
                this.idReclammation = idReclammation;
        }

        public String getDescription() {
                return motifReclamation;
        }

        public void setDescription(String description) {
                this.motifReclamation = description;
        }

        public LocalDateTime getDateEnvoie() {
                return dateEnvoie;
        }

        public void setDateEnvoie(LocalDateTime dateEnvoie) {
                this.dateEnvoie = dateEnvoie;
        }

        public TypeReclammation getTypeReclammation() {
                return typeReclammation;
        }

        public void setTypeReclammation(TypeReclammation typeReclammation) {
                this.typeReclammation = typeReclammation;
        }

        public StatutReclammation getStatutReclammation() {
                return statutReclammation;
        }

        public void setStatutReclammation(StatutReclammation statutReclammation) {
                this.statutReclammation = statutReclammation;
        }

        public String getDecisionPrise() {
                return decisionPrise;
        }

        public void setDecisionPrise(String decisionPrise) {
                this.decisionPrise = decisionPrise;
        }

        public LocalDateTime getDateResolution() {
                return dateResolution;
        }

        public void setDateResolution(LocalDateTime dateResolution) {
                this.dateResolution = dateResolution;
        }

        public Utilisateur getUtilisateur() {
                return utilisateur;
        }

        public void setUtilisateur(Utilisateur utilisateur) {
                this.utilisateur = utilisateur;
        }

        public Prestation getPrestation() {
                return prestation;
        }

        public void setPrestation(Prestation prestation) {
                this.prestation = prestation;
        }
}
