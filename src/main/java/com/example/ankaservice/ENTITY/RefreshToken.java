package com.example.ankaservice.ENTITY;


import jakarta.persistence.Entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "refresh_token")
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_refresh_token")
    private Long idRefreshToken;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_utilisateur", nullable = false)
    private Utilisateur utilisateur;

    @Column(name = "token_hash", nullable = false, unique = true, length = 255)
    private String tokenHash;

    @Column(name = "token_family", nullable = false, length = 100)
    private String tokenFamily;

    @Column(name = "date_creation", nullable = false)
    private LocalDateTime dateCreation;

    @Column(name = "date_expiration", nullable = false)
    private LocalDateTime dateExpiration;

    @Column(name = "date_revocation")
    private LocalDateTime dateRevocation;

    @Column(name = "estRevoque", nullable = false)
    private boolean estRevoque = false;

    @Column(name = "date_derniere_utilisation")
    private LocalDateTime dateDerniereUtilisation;

    //Les getters et setters


    public Long getIdRefreshToken() {
        return idRefreshToken;
    }

    public void setIdRefreshToken(Long idRefreshToken) {
        this.idRefreshToken = idRefreshToken;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public String getTokenHash() {
        return tokenHash;
    }

    public void setTokenHash(String tokenHash) {
        this.tokenHash = tokenHash;
    }

    public String getTokenFamily() {
        return tokenFamily;
    }

    public void setTokenFamily(String tokenFamily) {
        this.tokenFamily = tokenFamily;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDateTime getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDateTime dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public LocalDateTime getDateRevocation() {
        return dateRevocation;
    }

    public void setDateRevocation(LocalDateTime dateRevocation) {
        this.dateRevocation = dateRevocation;
    }

    public boolean isEstRevoque() {
        return estRevoque;
    }

    public void setEstRevoque(boolean estRevoque) {
        this.estRevoque = estRevoque;
    }

    public LocalDateTime getDateDerniereUtilisation() {
        return dateDerniereUtilisation;
    }

    public void setDateDerniereUtilisation(LocalDateTime dateDerniereUtilisation) {
        this.dateDerniereUtilisation = dateDerniereUtilisation;
    }
}
