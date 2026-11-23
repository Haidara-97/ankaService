package com.example.ankaservice.ENTITY;
import com.example.ankaservice.ENUM.StatutVerificationProfil;
import com.example.ankaservice.ENUM.TypePieceIdentite;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "Prestataire")
@Data

public class Prestataire {

        @Id
        @Column(name = "idPrestataire")
        private Long idPrestataire;

        @OneToOne
        @MapsId
        @JoinColumn(name = "idPrestataire")
        private Utilisateur utilisateur;

        @Column(name = "description", columnDefinition = "TEXT")
        private String description;

        @Column(name = "anneExperience")
        private Integer anneeExperience;

        @Column(name = "disponibilité")
        private Boolean disponibilite;

        @Column(name = "typePieceIdentite")
        @Enumerated(EnumType.STRING)
        private TypePieceIdentite typePieceIdentite;

        @Column(name = "pieceIentite")
        private String urlPieceIdentite;  // URL du document

        @Column(name = "noteMoyenne")
        private Double noteMoyenne;

        @Column(name = "motifRejet", columnDefinition = "TEXT")
        private String motifRejet;

        @Column(name = "statutVerificationProfil")
        @Enumerated(EnumType.STRING)
        private StatutVerificationProfil statutVerification;  // EN_ATTENTE, VERIFIE, REJETE

        // Relations
        @OneToMany(mappedBy = "prestataire")
        private List<PorteFolioPrestataire> portfolios;

        @OneToMany(mappedBy = "prestataire")
        private List<Demande> demandes;

        @OneToMany(mappedBy = "prestataire")
        private List<Discussion> discussions;

        @OneToMany(mappedBy = "prestataire")
        private Set<ServicePrestataire> servicesProposes = new HashSet<>();

        @OneToMany(mappedBy = "prestataire")
        private List<ZoneDeService> serviceZones = new ArrayList<>();

        @OneToMany(mappedBy = "prestataire")
        private List<HistoriqueVerificationPrestataire> historiquesVerifications
                = new ArrayList<>();

        @OneToMany(mappedBy = "prestataire")
        private List<Abonnement> abonnements = new ArrayList<>();

        // Les getters et setters


        public Long getIdPrestataire() {
                return idPrestataire;
        }

        public void setIdPrestataire(Long idPrestataire) {
                this.idPrestataire = idPrestataire;
        }

        public Utilisateur getUtilisateur() {
                return utilisateur;
        }

        public void setUtilisateur(Utilisateur utilisateur) {
                this.utilisateur = utilisateur;
        }

        public String getDescription() {
                return description;
        }

        public void setDescription(String description) {
                this.description = description;
        }

        public Integer getAnneeExperience() {
                return anneeExperience;
        }

        public void setAnneeExperience(Integer anneeExperience) {
                this.anneeExperience = anneeExperience;
        }

        public Boolean getDisponibilite() {
                return disponibilite;
        }

        public void setDisponibilite(Boolean disponibilite) {
                this.disponibilite = disponibilite;
        }

        public TypePieceIdentite getTypePieceIdentite() {
                return typePieceIdentite;
        }

        public void setTypePieceIdentite(TypePieceIdentite typePieceIdentite) {
                this.typePieceIdentite = typePieceIdentite;
        }

        public String getUrlPieceIdentite() {
                return urlPieceIdentite;
        }

        public void setUrlPieceIdentite(String urlPieceIdentite) {
                this.urlPieceIdentite = urlPieceIdentite;
        }

        public Double getNoteMoyenne() {
                return noteMoyenne;
        }

        public void setNoteMoyenne(Double noteMoyenne) {
                this.noteMoyenne = noteMoyenne;
        }

        public String getMotifRejet() {
                return motifRejet;
        }

        public void setMotifRejet(String motifRejet) {
                this.motifRejet = motifRejet;
        }

        public StatutVerificationProfil getStatutVerification() {
                return statutVerification;
        }

        public void setStatutVerification(StatutVerificationProfil statutVerification) {
                this.statutVerification = statutVerification;
        }

        public List<PorteFolioPrestataire> getPortfolios() {
                return portfolios;
        }

        public void setPortfolios(List<PorteFolioPrestataire> portfolios) {
                this.portfolios = portfolios;
        }

        public List<Demande> getDemandes() {
                return demandes;
        }

        public void setDemandes(List<Demande> demandes) {
                this.demandes = demandes;
        }

        public List<Discussion> getDiscussions() {
                return discussions;
        }

        public void setDiscussions(List<Discussion> discussions) {
                this.discussions = discussions;
        }

        public Set<ServicePrestataire> getServicesProposes() {
                return servicesProposes;
        }

        public void setServicesProposes(Set<ServicePrestataire> servicesProposes) {
                this.servicesProposes = servicesProposes;
        }

        public List<ZoneDeService> getServiceZones() {
                return serviceZones;
        }

        public void setServiceZones(List<ZoneDeService> serviceZones) {
                this.serviceZones = serviceZones;
        }

        public List<HistoriqueVerificationPrestataire> getHistoriquesVerifications() {
                return historiquesVerifications;
        }

        public void setHistoriquesVerifications(List<HistoriqueVerificationPrestataire> historiquesVerifications) {
                this.historiquesVerifications = historiquesVerifications;
        }

        public List<Abonnement> getAbonnements() {
                return abonnements;
        }

        public void setAbonnements(List<Abonnement> abonnements) {
                this.abonnements = abonnements;
        }
}
