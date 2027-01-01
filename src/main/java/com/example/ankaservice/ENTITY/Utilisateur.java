package com.example.ankaservice.ENTITY;
import com.example.ankaservice.ENUM.ModeActif;
import com.example.ankaservice.ENUM.StatutUtilisateur;
import org.hibernate.annotations.CreationTimestamp;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "Utilisateur")
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idUtilisateur")
    @EqualsAndHashCode.Include
    @ToString.Include
    private Long idUtilisateur;

    @Column(name = "prenomUtilisateur", nullable = false)
    private String prenom;

    @Column(name = "nomUtilisateur", nullable = false)
    private String nom;

    @Column(name = "numTelephone", unique = true, nullable = false)
    private String numeroTelephone;

    @Column(name = "motPasse", nullable = false)
    private String motDePasse;

    @Column(name = "photoprofil")
    private String photoProfil;

    @Column(name = "email", unique = true)
    private String email;

    @Column(nullable = false)
    private boolean telephoneVerifie = false;

    @CreationTimestamp
    @Column(name = "dateInscription", updatable = false)
    private LocalDateTime dateInscription;

    @Column(name = "statutUtilisateur")
    @Enumerated(EnumType.STRING)
    private StatutUtilisateur statutUtilisateur;

    // Les relations

    @ManyToMany
    @JoinTable(
            name = "utilisateur_role",
            joinColumns = @JoinColumn(name = "idUtilisateur"),
            inverseJoinColumns = @JoinColumn(name = "idRole")
    )
    private Set<Role> roles = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "idVille")
    private Ville ville;

    // Relations
    @OneToOne(mappedBy = "utilisateur", cascade = CascadeType.ALL)
    private Prestataire prestataire;

    @OneToMany(mappedBy = "utilisateur")
    private List<Demande> demandes;

    @OneToMany(mappedBy = "utilisateur")
    private List<Discussion> discussions;

    @OneToMany(mappedBy = "utilisateur")
    private List<NotificationUtilisateur> notificationsUtilisateur;

    @Enumerated(EnumType.STRING)
    @Column(name = "modeActif")
    private ModeActif modeActif;

    @Column(nullable = false)
    private boolean changementMotDePasseObligatoire = false;

    @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL)
    private List<Reclammations> reclammations;

    @OneToMany(mappedBy = "administrateur")
    private List<HistoriqueVerificationPrestataire> verificationsEffectuees
            = new ArrayList<>();

    // Les getters et setters


    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNumeroTelephone() {
        return numeroTelephone;
    }

    public void setNumeroTelephone(String numeroTelephone) {
        this.numeroTelephone = numeroTelephone;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getPhotoProfil() {
        return photoProfil;
    }

    public void setPhotoProfil(String photoProfil) {
        this.photoProfil = photoProfil;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDateTime dateInscription) {
        this.dateInscription = dateInscription;
    }

    public StatutUtilisateur getStatutUtilisateur() {
        return statutUtilisateur;
    }

    public void setStatutUtilisateur(StatutUtilisateur statutUtilisateur) {
        this.statutUtilisateur = statutUtilisateur;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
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

    public List<NotificationUtilisateur> getNotificationsUtilisateur() {
        return notificationsUtilisateur;
    }

    public void setNotificationsUtilisateur(List<NotificationUtilisateur> notificationsUtilisateur) {
        this.notificationsUtilisateur = notificationsUtilisateur;
    }

    public ModeActif getModeActif() {
        return modeActif;
    }

    public void setModeActif(ModeActif modeActif) {
        this.modeActif = modeActif;
    }

    public List<Reclammations> getReclammations() {
        return reclammations;
    }

    public void setReclammations(List<Reclammations> reclammations) {
        this.reclammations = reclammations;
    }

    public List<HistoriqueVerificationPrestataire> getVerificationsEffectuees() {
        return verificationsEffectuees;
    }

    public void setVerificationsEffectuees(List<HistoriqueVerificationPrestataire> verificationsEffectuees) {
        this.verificationsEffectuees = verificationsEffectuees;
    }

    public boolean isTelephoneVerifie() {
        return telephoneVerifie;
    }

    public void setTelephoneVerifie(boolean telephoneVerifie) {
        this.telephoneVerifie = telephoneVerifie;
    }

    public boolean isChangementMotDePasseObligatoire() {
        return changementMotDePasseObligatoire;
    }

    public void setChangementMotDePasseObligatoire(boolean changementMotDePasseObligatoire) {
        this.changementMotDePasseObligatoire = changementMotDePasseObligatoire;
    }
}


