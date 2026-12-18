package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.TypeAction;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "journal_action_admins")
public class JournalActionAdmins {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idJournal")
    private Long idJournal;

    // Administrateur ayant effectué l'action

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idAdministrateur", nullable = false)
    private Utilisateur administrateur;

    @Enumerated(EnumType.STRING)
    @Column(name = "typeAction", nullable = false)
    private TypeAction typeAction;

    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "entiteConcernee", nullable = false)
    private String entiteConcernee;

    @Column(name = "idElementConcerne")
    private Long idElementConcerne;

    @Column(name = "anciennesValeurs", columnDefinition = "TEXT")
    private String anciennesValeurs;

    @Column(name = "nouvellesValeurs", columnDefinition = "TEXT")
    private String nouvellesValeurs;

    @CreationTimestamp
    @Column(name = "dateAction", nullable = false, updatable = false)
    private LocalDateTime dateAction;

    @Column(name = "adresseIP", length = 45, updatable = false)
    private String adresseIP;
}
