package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutDevis;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Devis")
@Data

public class Devis {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idDevis")
        private Long idDevis;

        @Column(name = "description", columnDefinition = "TEXT")
        private String descriptionDevis;

        @Column(name = "montantTotal")
        private Double montantTotal;

        @CreationTimestamp
        @Column(name = "dateEnvoie", updatable = false)
        private LocalDateTime dateEnvoie;

        @Column(name = "obligationAvance")
        private Boolean avanceObligatoire;

        @Column(name = "montantAvance")
        private Double montantAvance;

        @Column(name = "version")
        private Integer version;

        @Column(name = "statutDevis")
        @Enumerated(EnumType.STRING)
        private StatutDevis statutDevis;  // EN_ATTENTE, ACCEPTE, REFUSE, MODIFICATION

        @OneToMany(mappedBy = "devis", cascade = CascadeType.ALL)
        private List<ElementDevis> elements;

        @OneToOne(mappedBy = "devis")
        private PaiementPrestation paiement;

        @OneToMany(mappedBy = "devis")
        private List<RevisionDevis> revisions;

        // Les getters et setters


        public Long getIdDevis() {
                return idDevis;
        }

        public void setIdDevis(Long idDevis) {
                this.idDevis = idDevis;
        }

        public String getDescriptionDevis() {
                return descriptionDevis;
        }

        public void setDescriptionDevis(String descriptionDevis) {
                this.descriptionDevis = descriptionDevis;
        }

        public Double getMontantTotal() {
                return montantTotal;
        }

        public void setMontantTotal(Double montantTotal) {
                this.montantTotal = montantTotal;
        }

        public LocalDateTime getDateEnvoie() {
                return dateEnvoie;
        }

        public void setDateEnvoie(LocalDateTime dateEnvoie) {
                this.dateEnvoie = dateEnvoie;
        }

        public Boolean getAvanceObligatoire() {
                return avanceObligatoire;
        }

        public void setAvanceObligatoire(Boolean avanceObligatoire) {
                this.avanceObligatoire = avanceObligatoire;
        }

        public Double getMontantAvance() {
                return montantAvance;
        }

        public void setMontantAvance(Double montantAvance) {
                this.montantAvance = montantAvance;
        }

        public Integer getVersion() {
                return version;
        }

        public void setVersion(Integer version) {
                this.version = version;
        }

        public StatutDevis getStatutDevis() {
                return statutDevis;
        }

        public void setStatutDevis(StatutDevis statutDevis) {
                this.statutDevis = statutDevis;
        }

        public List<ElementDevis> getElements() {
                return elements;
        }

        public void setElements(List<ElementDevis> elements) {
                this.elements = elements;
        }

        public PaiementPrestation getPaiement() {
                return paiement;
        }

        public void setPaiement(PaiementPrestation paiement) {
                this.paiement = paiement;
        }

        public List<RevisionDevis> getRevisions() {
                return revisions;
        }

        public void setRevisions(List<RevisionDevis> revisions) {
                this.revisions = revisions;
        }
}

