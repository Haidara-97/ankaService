package com.example.ankaservice.ENTITY;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "ZoneDeServices")
@Data

public class ZoneDeService {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idZone")
        private Long idZone;

        @Column(name = "nomZone", length = 100)
        private String nomZone;

        @Column(name = "latitude", nullable = false)
        private Double latitude;

        @Column(name = "longitude", nullable = false)
        private Double longitude;

        @Column(name = "rayonKm", nullable = false)
        private Double rayonKm;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "idVille", nullable = false)
        private Ville ville;

        @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @JoinColumn(name = "idPrestataire", nullable = false)
        private Prestataire prestataire;

        // Les getters et setters


        public Long getIdZone() {
                return idZone;
        }

        public void setIdZone(Long idZone) {
                this.idZone = idZone;
        }

        public String getNomZone() {
                return nomZone;
        }

        public void setNomZone(String nomZone) {
                this.nomZone = nomZone;
        }

        public Double getLatitude() {
                return latitude;
        }

        public void setLatitude(Double latitude) {
                this.latitude = latitude;
        }

        public Double getLongitude() {
                return longitude;
        }

        public void setLongitude(Double longitude) {
                this.longitude = longitude;
        }

        public Double getRayonKm() {
                return rayonKm;
        }

        public void setRayonKm(Double rayonKm) {
                this.rayonKm = rayonKm;
        }

        public Ville getVille() {
                return ville;
        }

        public void setVille(Ville ville) {
                this.ville = ville;
        }

        public Prestataire getPrestataire() {
                return prestataire;
        }

        public void setPrestataire(Prestataire prestataire) {
                this.prestataire = prestataire;
        }
}
