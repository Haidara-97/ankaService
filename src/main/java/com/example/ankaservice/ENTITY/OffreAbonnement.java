package com.example.ankaservice.ENTITY;


import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "offre_abonnement")
public class OffreAbonnement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idOffre")
    private Long idOffre;

    @Column(nullable = false, length = 100)
    private String nomOffre;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Integer dureeJours;

    @Column(nullable = false)
    private Double prix;

    @Column(nullable = false)
    private Boolean estActive = true;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime dateCreation;

    @UpdateTimestamp
    private LocalDateTime dateModification;

    @OneToMany(mappedBy = "offreAbonnement")
    private List<Abonnement> abonnements = new ArrayList<>();
}
