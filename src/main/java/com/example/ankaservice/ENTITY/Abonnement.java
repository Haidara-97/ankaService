package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutAbonnement;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "Abonnement")
@Data
public class Abonnement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAbonnement")
    private Long idAbonnement;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime dateSouscription;

    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;

    @Column(nullable = false)
    private Integer dureeJours;

    @Column(nullable = false)
    private Double montantPaye;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutAbonnement statutAbonnement;

    @Column(nullable = false)
    private Boolean estRenouvellement = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPrestataire", nullable = false)
    private Prestataire prestataire;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idOffre", nullable = false)
    private OffreAbonnement offreAbonnement;

    @OneToMany(mappedBy = "abonnement")
    private List<PaiementAbonnement> paiementsAbonnement = new ArrayList<>();
}
