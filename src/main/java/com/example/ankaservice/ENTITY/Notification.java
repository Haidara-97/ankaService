package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutPorteFolio;
import com.example.ankaservice.ENUM.TypeNotification;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "Notification")
@Data

public class Notification {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idNotification")
        private Long idNotification;

        @Column(name = "titre")
        private String titreNotification;

        @Column(name = "contenu", columnDefinition = "TEXT")
        private String contenuNotification;

        @Enumerated(EnumType.STRING)
        @Column(name = "typeNotification", nullable = false)
        private TypeNotification typeNotification;

        @OneToMany(mappedBy = "notification")
        private List<NotificationUtilisateur> utilisateurNotifications;
    }
