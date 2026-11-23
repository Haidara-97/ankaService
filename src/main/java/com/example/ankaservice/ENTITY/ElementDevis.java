package com.example.ankaservice.ENTITY;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ElementFactureDevis")
@Data

public class ElementDevis {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idElement")
        private Long idElement;

        @Column(name = "designation")
        private String designationElement;

        @Column(name = "quantite")
        private Integer quantite;

        @Column(name = "prix")
        private Double prixUnitaire;

        @ManyToOne
        @JoinColumn(name = "idDevis")
        private Devis devis;
    }

