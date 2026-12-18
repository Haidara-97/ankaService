package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutDemande;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Demande")
@Data

public class Demande {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idDemande")
        private Long idDemande;

        @Column(name = "description", columnDefinition = "TEXT")
        private String description;

        @ManyToOne
        @JoinColumn(name = "idUtilisateur")
        private Utilisateur utilisateur;

        @ManyToOne
        @JoinColumn(name = "idService")
        private ServicePropose service;

        @ManyToOne
        @JoinColumn(name = "idPrestataire")
        private Prestataire prestataire;

        @Column(name = "dateRealisatioSouhaite")
        private LocalDate dateRealisationSouhaite;

        @CreationTimestamp
        @Column(name = "dateEnvoie", updatable = false)
        private LocalDateTime dateEnvoie;

        @Column(name = "statutDemande")
        @Enumerated(EnumType.STRING)
        private StatutDemande statutDemande;

        @OneToOne(mappedBy = "demandes")
        private Prestation prestation;
    }


