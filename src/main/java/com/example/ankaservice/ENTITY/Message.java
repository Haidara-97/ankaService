package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.TypeMessage;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "Message")
@Data

public class Message {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idMessage")
        private Long idMessage;

        @Enumerated(EnumType.STRING)
        @Column(name = "typeMessage", nullable = false)
        private TypeMessage typeMessage;

        @Column(name = "contenu", columnDefinition = "TEXT")
        private String contenu;

        @CreationTimestamp
        @Column(name = "dateEnvoie", updatable = false)
        private LocalDateTime dateEnvoie;

        @Column(name = "lu")
        private Boolean estLu;  // true = lu

        @ManyToOne
        @JoinColumn(name = "idSession")
        private SessionDiscussion session;
    }
