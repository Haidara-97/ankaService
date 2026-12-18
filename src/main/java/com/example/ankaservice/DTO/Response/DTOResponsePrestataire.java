package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.Disponibilite;
import com.example.ankaservice.ENUM.StatutVerificationProfil;
import com.example.ankaservice.ENUM.TypePieceIdentite;

import java.util.List;
import java.util.Set;

public class DTOResponsePrestataire {
    private Long idPrestataire;

    private String description;
    private Integer anneeExperience;
    private Disponibilite disponibilite;

    private TypePieceIdentite typePieceIdentite;
    private StatutVerificationProfil statutVerification;
    private String motifRejet;

    private Double noteMoyenne;

    private Long idUtilisateur;
    private String nomUtilisateur;
    private String prenomUtilisateur;
    private String photoProfil;

    private Set<DTOResponseServicePrestataire> servicesProposes;
    private List<DTOResponseZoneService> serviceZones;

    public Long getIdPrestataire() {
        return idPrestataire;
    }

    public void setIdPrestataire(Long idPrestataire) {
        this.idPrestataire = idPrestataire;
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

    public Disponibilite getDisponibilite() {
        return disponibilite;
    }

    public void setDisponibilite(Disponibilite disponibilite) {
        this.disponibilite = disponibilite;
    }

    public TypePieceIdentite getTypePieceIdentite() {
        return typePieceIdentite;
    }

    public void setTypePieceIdentite(TypePieceIdentite typePieceIdentite) {
        this.typePieceIdentite = typePieceIdentite;
    }

    public StatutVerificationProfil getStatutVerification() {
        return statutVerification;
    }

    public void setStatutVerification(StatutVerificationProfil statutVerification) {
        this.statutVerification = statutVerification;
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }

    public Double getNoteMoyenne() {
        return noteMoyenne;
    }

    public void setNoteMoyenne(Double noteMoyenne) {
        this.noteMoyenne = noteMoyenne;
    }

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getPrenomUtilisateur() {
        return prenomUtilisateur;
    }

    public void setPrenomUtilisateur(String prenomUtilisateur) {
        this.prenomUtilisateur = prenomUtilisateur;
    }

    public String getPhotoProfil() {
        return photoProfil;
    }

    public void setPhotoProfil(String photoProfil) {
        this.photoProfil = photoProfil;
    }

    public Set<DTOResponseServicePrestataire> getServicesProposes() {
        return servicesProposes;
    }

    public void setServicesProposes(Set<DTOResponseServicePrestataire> servicesProposes) {
        this.servicesProposes = servicesProposes;
    }

    public List<DTOResponseZoneService> getServiceZones() {
        return serviceZones;
    }

    public void setServiceZones(List<DTOResponseZoneService> serviceZones) {
        this.serviceZones = serviceZones;
    }
}
