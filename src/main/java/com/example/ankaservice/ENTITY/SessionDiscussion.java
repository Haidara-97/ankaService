package com.example.ankaservice.ENTITY;
import com.example.ankaservice.ENUM.StatutSession;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "SessionDiscussion")
@Data

public class SessionDiscussion {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idSession")
        private Long id;

        @Column(name = "datedebut")
        private LocalDateTime startDate;

        @Column(name = "dateFin")
        private LocalDateTime endDate;

        @Column(name = "statutSession")
        @Enumerated(EnumType.STRING)
        private StatutSession statutSession;  // ACTIVE, TERMINEE

        @OneToOne
        @JoinColumn(name = "idPrestation")
        private Prestation prestation;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "idDiscussion", nullable = false)
        private Discussion discussion;

        @OneToMany(mappedBy = "session")
        private List<Message> messages;

        // Les getters et setters


        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public LocalDateTime getStartDate() {
                return startDate;
        }

        public void setStartDate(LocalDateTime startDate) {
                this.startDate = startDate;
        }

        public LocalDateTime getEndDate() {
                return endDate;
        }

        public void setEndDate(LocalDateTime endDate) {
                this.endDate = endDate;
        }

        public StatutSession getStatutSession() {
                return statutSession;
        }

        public void setStatutSession(StatutSession statutSession) {
                this.statutSession = statutSession;
        }

        public Prestation getPrestation() {
                return prestation;
        }

        public void setPrestation(Prestation prestation) {
                this.prestation = prestation;
        }

        public Discussion getDiscussion() {
                return discussion;
        }

        public void setDiscussion(Discussion discussion) {
                this.discussion = discussion;
        }

        public List<Message> getMessages() {
                return messages;
        }

        public void setMessages(List<Message> messages) {
                this.messages = messages;
        }
}

