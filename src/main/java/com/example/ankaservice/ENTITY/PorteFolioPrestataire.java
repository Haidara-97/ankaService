package com.example.ankaservice.ENTITY;
import com.example.ankaservice.ENUM.StatutPorteFolio;
import com.example.ankaservice.ENUM.StatutServicePrestataire;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "PorteFolioPrestataire")
@Data

public class PorteFolioPrestataire {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idPorteFolio")
        private Long idPorteFolio;

        @Column(name = "titre")
        private String title;

        @Column(name = "description", columnDefinition = "TEXT")
        private String description;

        @Column(name = "nbresVues")
        private Integer nbresVues;

        @Column(name = "dateSuppression")
        private LocalDateTime dateSuppression;

        @Enumerated(EnumType.STRING)
        @Column(name = "statutPorteFolio", nullable = false)
        private StatutPorteFolio statutPorteFolio;  // true = actif, false = supprimé

        @ManyToOne
        @JoinColumn(name = "idPrestataire")
        private Prestataire prestataire;

        @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL)
        private List<MediaPorteFolio> medias;
}
