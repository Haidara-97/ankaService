package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutPaiement;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "PaiementPrestation",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_reference_interne",
                        columnNames = "referenceInterne"
                )
        }
           )
@Data

public class PaiementPrestation {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idPaiement")
        private Long idPaiement;

        @Column(name = "referenceInterne", unique = true)
        private String referenceInterne;

        @Column(unique = true)
        private String referenceTransaction;


        @Column(name = "typePaiement")
        private String typePaiement;  // CARTE, VIREMENT, MOBILE_MONEY

        @Column(name = "montant")
        private Double montant;

        @Column(name = "datePaiement")
        private LocalDateTime datePaiement;

        @Column(name = "modePaiement")
        private String modePaiement;  // ONLINE, OFFLINE

        @Column(name = "statutPaiement")
        @Enumerated(EnumType.STRING)
        private StatutPaiement statutpaiement;


        @OneToOne
        @JoinColumn(name = "idDevis")
        private Devis devis;
    }

