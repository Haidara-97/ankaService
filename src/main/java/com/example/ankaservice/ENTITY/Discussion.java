package com.example.ankaservice.ENTITY;
import com.example.ankaservice.ENUM.StatutDiscussion;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Discussion")
@Data

public class Discussion {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idDiscussion")
        private Long idDiscussion;

        @Column(name = "statutDiscussion")
        @Enumerated(EnumType.STRING)
        private StatutDiscussion statutDiscussion;  // true = active

        @CreationTimestamp
        @Column(name = "dateCreation", updatable = false)
        private LocalDateTime dateCreationDiscussion;

        @ManyToOne
        @JoinColumn(name = "idUtilisateur")
        private Utilisateur utilisateur;

        @ManyToOne
        @JoinColumn(name = "idPrestataire")
        private Prestataire prestataire;

        @OneToMany(mappedBy = "discussion")
        private List<SessionDiscussion> sessions = new ArrayList<>();

        // Les getters et les setters


        public Long getIdDiscussion() {
                return idDiscussion;
        }

        public void setIdDiscussion(Long idDiscussion) {
                this.idDiscussion = idDiscussion;
        }

        public StatutDiscussion getStatutDiscussion() {
                return statutDiscussion;
        }

        public void setStatutDiscussion(StatutDiscussion statutDiscussion) {
                this.statutDiscussion = statutDiscussion;
        }

        public LocalDateTime getDateCreationDiscussion() {
                return dateCreationDiscussion;
        }

        public void setDateCreationDiscussion(LocalDateTime dateCreationDiscussion) {
                this.dateCreationDiscussion = dateCreationDiscussion;
        }

        public Utilisateur getUtilisateur() {
                return utilisateur;
        }

        public void setUtilisateur(Utilisateur utilisateur) {
                this.utilisateur = utilisateur;
        }

        public Prestataire getPrestataire() {
                return prestataire;
        }

        public void setPrestataire(Prestataire prestataire) {
                this.prestataire = prestataire;
        }

        public List<SessionDiscussion> getSessions() {
                return sessions;
        }

        public void setSessions(List<SessionDiscussion> sessions) {
                this.sessions = sessions;
        }
}
