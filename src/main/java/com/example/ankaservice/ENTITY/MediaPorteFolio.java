package com.example.ankaservice.ENTITY;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "MediaPorteFolio")
@Data

public class MediaPorteFolio {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "idMedia")
        private Long idMedia;

        @Column(name = "typeMedia")
        private String mediaType;  // IMAGE, VIDEO, PDF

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

        public String getMediaType() {
                return mediaType;
        }

        public void setMediaType(String mediaType) {
                this.mediaType = mediaType;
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
