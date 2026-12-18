
package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutServicePrestataire;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(
        name = "service_prestataire",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_service_prestataire",
                        columnNames = {"idService", "idPrestataire"}
                )
        }
)
@Data
public class ServicePrestataire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idServicePrestataire")
    private Long idServicePrestataire;

    @Column(name = "montantDeBase", nullable = false)
    private Double montantDeBase;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false)
    private StatutServicePrestataire statutServicePrestataire;

    // Relation avec le service
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idService", nullable = false)
    private ServicePropose service;

    // Relation avec le prestataire
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idPrestataire", nullable = false)
    private Prestataire prestataire;
}
