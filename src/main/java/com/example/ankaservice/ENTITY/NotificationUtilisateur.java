package com.example.ankaservice.ENTITY;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "Notificationutilisateur")
@Data

public class NotificationUtilisateur {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long idNotificationutilisateur;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "idNotification")
        private Notification notification;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "idUtilisateur")
        private Utilisateur utilisateur;

        @Column(name = "titreAffiche")
        private String titreAffiche;

        @Column(name = "contenuAffiche", columnDefinition = "TEXT")
        private String contenuAffiche;

        @CreationTimestamp
        @Column(name = "dateEnvoie", updatable = false)
        private LocalDateTime dateEnvoie;

        @Column(name = "estLu")
        private Boolean estLu;  // true = lu
    }
