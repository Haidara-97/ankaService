package com.example.ankaservice.ENTITY;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "Note")
@Data

public class Note {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idNote")
        private Long idNote;

        @Column(name = "pointNote", nullable = false)
        private Double pointDonne;

        @Column(name = "commentaire", columnDefinition = "TEXT")
        private String commentaire;

        @CreationTimestamp
        @Column(name = "dateNotation", nullable = false, updatable = false)
        private LocalDateTime dateNotation;

        @OneToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(
                name = "idPrestation",
                nullable = false,
                unique = true
        )
        private Prestation prestation;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "idClient", nullable = false)
        private Utilisateur client;
}
