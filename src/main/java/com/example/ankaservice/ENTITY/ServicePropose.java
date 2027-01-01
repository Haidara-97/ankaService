package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutServicePrestataire;
import com.example.ankaservice.ENUM.StatutServicePropose;
import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "service_propose")
@Data

public class ServicePropose {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idService")
        private Long idService;

        @Column(name = "nom", nullable = false)
        private String nomService;

        @Column(name = "description", columnDefinition = "TEXT")
        private String descriptionService;

        // Relation avec la catégorie
        @ManyToOne
        @JoinColumn(name = "idCat", nullable = false)
        private CategorieService categorie;

        // Relation avec les prestataires
        @OneToMany(mappedBy = "service")
        private Set<ServicePrestataire> servicesPrestataires = new HashSet<>();

        // Relation avec les demandes
        @OneToMany(mappedBy = "service")
        private Set<Demande> demandes = new HashSet<>();

        @Enumerated(EnumType.STRING)
        @Column(name = "statut", nullable = false)
        private StatutServicePropose statutServicePropose;

        // les getters et setters


        public Long getIdService() {
                return idService;
        }

        public void setIdService(Long idService) {
                this.idService = idService;
        }

        public String getNomService() {
                return nomService;
        }

        public void setNomService(String nomService) {
                this.nomService = nomService;
        }

        public String getDescriptionService() {
                return descriptionService;
        }

        public void setDescriptionService(String descriptionService) {
                this.descriptionService = descriptionService;
        }

        public CategorieService getCategorie() {
                return categorie;
        }

        public void setCategorie(CategorieService categorie) {
                this.categorie = categorie;
        }


        public Set<Demande> getDemandes() {
                return demandes;
        }

        public void setDemandes(Set<Demande> demandes) {
                this.demandes = demandes;
        }

        public Set<ServicePrestataire> getServicesPrestataires() {
                return servicesPrestataires;
        }

        public void setServicesPrestataires(Set<ServicePrestataire> servicesPrestataires) {
                this.servicesPrestataires = servicesPrestataires;
        }

        public StatutServicePropose getStatutServicePropose() {
                return statutServicePropose;
        }

        public void setStatutServicePropose(StatutServicePropose statutServicePropose) {
                this.statutServicePropose = statutServicePropose;
        }
}
