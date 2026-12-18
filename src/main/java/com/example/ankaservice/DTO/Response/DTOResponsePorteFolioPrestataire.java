package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutPorteFolio;

import java.time.LocalDateTime;
import java.util.List;

public class DTOResponsePorteFolioPrestataire {
    private Long idPorteFolio;
    private String title;
    private String description;
    private Integer nbresVues;
    private LocalDateTime dateSuppression;
    private StatutPorteFolio statutPorteFolio;

    private Long idPrestataire;

    private List<DTOResponseMediaPorteFolio> medias;


    public Long getIdPorteFolio() {
        return idPorteFolio;
    }

    public void setIdPorteFolio(Long idPorteFolio) {
        this.idPorteFolio = idPorteFolio;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getNbresVues() {
        return nbresVues;
    }

    public void setNbresVues(Integer nbresVues) {
        this.nbresVues = nbresVues;
    }

    public LocalDateTime getDateSuppression() {
        return dateSuppression;
    }

    public void setDateSuppression(LocalDateTime dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public StatutPorteFolio getStatutPorteFolio() {
        return statutPorteFolio;
    }

    public void setStatutPorteFolio(StatutPorteFolio statutPorteFolio) {
        this.statutPorteFolio = statutPorteFolio;
    }

    public Long getIdPrestataire() {
        return idPrestataire;
    }

    public void setIdPrestataire(Long idPrestataire) {
        this.idPrestataire = idPrestataire;
    }

    public List<DTOResponseMediaPorteFolio> getMedias() {
        return medias;
    }

    public void setMedias(List<DTOResponseMediaPorteFolio> medias) {
        this.medias = medias;
    }
}
