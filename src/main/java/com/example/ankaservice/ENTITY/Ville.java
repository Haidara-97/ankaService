package com.example.ankaservice.ENTITY;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Ville")
@Data
public class Ville {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idVille")
        private Long idVille;

        @Column(name = "nomVille", nullable = false)
        private String nomVille;

        @ManyToOne
        @JoinColumn(name = "idPays")
        private Pays pays;

        @OneToMany(mappedBy = "ville")
        private List<Utilisateur> utilisateurs;

        @OneToMany(mappedBy = "ville")
        private List<ZoneDeService> serviceZones = new ArrayList<>();

        // les getters et setters


        public Long getIdVille() {
                return idVille;
        }

        public void setIdVille(Long idVille) {
                this.idVille = idVille;
        }

        public String getNomVille() {
                return nomVille;
        }

        public void setNomVille(String nomVille) {
                this.nomVille = nomVille;
        }

        public Pays getPays() {
                return pays;
        }

        public void setPays(Pays pays) {
                this.pays = pays;
        }

        public List<Utilisateur> getUtilisateurs() {
                return utilisateurs;
        }

        public void setUtilisateurs(List<Utilisateur> utilisateurs) {
                this.utilisateurs = utilisateurs;
        }

        public List<ZoneDeService> getServiceZones() {
                return serviceZones;
        }

        public void setServiceZones(List<ZoneDeService> serviceZones) {
                this.serviceZones = serviceZones;
        }
}
