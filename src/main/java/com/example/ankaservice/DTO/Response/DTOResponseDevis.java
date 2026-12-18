package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutDevis;

import java.time.LocalDateTime;
import java.util.List;

public class DTOResponseDevis {
    private Long idDevis;

    private String descriptionDevis;

    private Double montantTotal;

    private LocalDateTime dateEnvoie;

    private Boolean avanceObligatoire;

    private Double montantAvance;

    private Integer version;

    private StatutDevis statutDevis;

    private Long prestationId;

    private List<DTOResponseElementDevis> elements;


    public Long getIdDevis() {
        return idDevis;
    }

    public void setIdDevis(Long idDevis) {
        this.idDevis = idDevis;
    }

    public String getDescriptionDevis() {
        return descriptionDevis;
    }

    public void setDescriptionDevis(String descriptionDevis) {
        this.descriptionDevis = descriptionDevis;
    }

    public Double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(Double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public LocalDateTime getDateEnvoie() {
        return dateEnvoie;
    }

    public void setDateEnvoie(LocalDateTime dateEnvoie) {
        this.dateEnvoie = dateEnvoie;
    }

    public Boolean getAvanceObligatoire() {
        return avanceObligatoire;
    }

    public void setAvanceObligatoire(Boolean avanceObligatoire) {
        this.avanceObligatoire = avanceObligatoire;
    }

    public Double getMontantAvance() {
        return montantAvance;
    }

    public void setMontantAvance(Double montantAvance) {
        this.montantAvance = montantAvance;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public StatutDevis getStatutDevis() {
        return statutDevis;
    }

    public void setStatutDevis(StatutDevis statutDevis) {
        this.statutDevis = statutDevis;
    }

    public Long getPrestationId() {
        return prestationId;
    }

    public void setPrestationId(Long prestationId) {
        this.prestationId = prestationId;
    }

    public List<DTOResponseElementDevis> getElements() {
        return elements;
    }

    public void setElements(List<DTOResponseElementDevis> elements) {
        this.elements = elements;
    }
}
