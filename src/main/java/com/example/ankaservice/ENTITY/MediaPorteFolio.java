package com.example.ankaservice.ENTITY;

import com.example.ankaservice.ENUM.StatutVerificationProfil;
import com.example.ankaservice.ENUM.TypeMedia;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "MediaPorteFolio")
@Data

public class MediaPorteFolio {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idMedia")
        private Long idMedia;

        @NotNull
        @Enumerated(EnumType.STRING)
        @Column(name = "typeMedia", nullable = false)
        private TypeMedia typeMedia;

        @Column(name = "urlMedia")
        private String mediaUrl;

        @Column(name = "ordre")
        private Integer ordre;

        @ManyToOne
        @JoinColumn(name = "idPorteFolio")
        private PorteFolioPrestataire portfolio;

        // Les getters et setters


        public Long getIdMedia() {
                return idMedia;
        }

        public void setIdMedia(Long idMedia) {
                this.idMedia = idMedia;
        }


        public @NotNull TypeMedia getTypeMedia() {
                return typeMedia;
        }

        public void setTypeMedia(@NotNull TypeMedia typeMedia) {
                this.typeMedia = typeMedia;
        }

        public String getMediaUrl() {
                return mediaUrl;
        }

        public void setMediaUrl(String mediaUrl) {
                this.mediaUrl = mediaUrl;
        }

        public Integer getOrdre() {
                return ordre;
        }

        public void setOrdre(Integer ordre) {
                this.ordre = ordre;
        }

        public PorteFolioPrestataire getPortfolio() {
                return portfolio;
        }

        public void setPortfolio(PorteFolioPrestataire portfolio) {
                this.portfolio = portfolio;
        }
}
