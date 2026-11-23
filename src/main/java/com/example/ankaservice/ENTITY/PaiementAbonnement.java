package com.example.ankaservice.ENTITY;


import com.example.ankaservice.ENUM.MoyenPaiement;
import com.example.ankaservice.ENUM.StatutPaiement;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "paiement_abonnement",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_reference_interne",
                        columnNames = "referenceInterne"
                )
        }
)
public class PaiementAbonnement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPaiementAbonnement")
    private Long idPaiementAbonnement;

    @Column(nullable = false, unique = true)
    private String referenceInterne;

    @Column(unique = true)
    private String referenceTransaction;

    @Column(nullable = false)
    private Double montant;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MoyenPaiement moyenPaiement;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutPaiement statutPaiement;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime datePaiement;

    private LocalDateTime dateConfirmation;

    @Column(nullable = false)
    private String numeroTelephone;

    @Column(length = 500)
    private String motifEchec;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAbonnement", nullable = false)
    private Abonnement abonnement;
}
