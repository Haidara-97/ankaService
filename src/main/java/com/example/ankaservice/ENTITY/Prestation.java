package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutPrestation;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Prestation")
public class Prestation {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idPrestation")
        private Long idPrestation;

        @Column(name = "dateDebut")
        private LocalDateTime dateDebut;

        @Column(name = "dateFin")
        private LocalDateTime dateFin;

        @Column(name = "statutPrestation")
        @Enumerated(EnumType.STRING)
        private StatutPrestation statutPrestation;

        @Column(name = "montantFinal")
        private Double montantFinal;

        @OneToOne
        @JoinColumn(name = "idDemande")
        private Demande demandes;

        @OneToOne(mappedBy = "prestation", fetch = FetchType.LAZY)
        private Note note;

        @OneToOne(mappedBy = "prestation")
        private SessionDiscussion session;

        @OneToOne(mappedBy = "prestation")
        private LieuIntervention lieuIntervention;

        // Les getters et setters


        public Long getIdPrestation() {
                return idPrestation;
        }

        public void setIdPrestation(Long idPrestation) {
                this.idPrestation = idPrestation;
        }

        public LocalDateTime getDateDebut() {
                return dateDebut;
        }

        public void setDateDebut(LocalDateTime dateDebut) {
                this.dateDebut = dateDebut;
        }

        public LocalDateTime getDateFin() {
                return dateFin;
        }

        public void setDateFin(LocalDateTime dateFin) {
                this.dateFin = dateFin;
        }

        public StatutPrestation getStatutPrestation() {
                return statutPrestation;
        }

        public void setStatutPrestation(StatutPrestation statutPrestation) {
                this.statutPrestation = statutPrestation;
        }

        public Double getMontantFinal() {
                return montantFinal;
        }

        public void setMontantFinal(Double montantFinal) {
                this.montantFinal = montantFinal;
        }

        public Demande getDemandes() {
                return demandes;
        }

        public void setDemandes(Demande demandes) {
                this.demandes = demandes;
        }



        public SessionDiscussion getSession() {
                return session;
        }

        public Note getNote() {
                return note;
        }

        public void setNote(Note note) {
                this.note = note;
        }

        public void setSession(SessionDiscussion session) {
                this.session = session;
        }

        public LieuIntervention getLieuIntervention() {
                return lieuIntervention;
        }

        public void setLieuIntervention(LieuIntervention lieuIntervention) {
                this.lieuIntervention = lieuIntervention;
        }
}

