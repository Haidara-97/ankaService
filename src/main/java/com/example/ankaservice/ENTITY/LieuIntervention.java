package com.example.ankaservice.ENTITY;
import com.example.ankaservice.ENUM.OrigineLieu;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "LieuIntervention")
public class LieuIntervention {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idLieuIntervention")
    private Long idLieuIntervention;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "adresse")
    private String adresse;

    @Column(name = "precisionAdresse")
    private String precisionAdresse;

    @Column(name = "dateConfirmation")
    private LocalDateTime dateConfirmation;

    @Enumerated(EnumType.STRING)
    @Column(name = "origineLieu")
    private OrigineLieu origineLieu;

    @OneToOne
    @JoinColumn(name = "idPrestation", nullable = false, unique = true)
    private Prestation prestation;

    // Les getters et setters


    public Long getIdLieuIntervention() {
        return idLieuIntervention;
    }

    public void setIdLieuIntervention(Long idLieuIntervention) {
        this.idLieuIntervention = idLieuIntervention;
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

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getPrecisionAdresse() {
        return precisionAdresse;
    }

    public void setPrecisionAdresse(String precisionAdresse) {
        this.precisionAdresse = precisionAdresse;
    }

    public LocalDateTime getDateConfirmation() {
        return dateConfirmation;
    }

    public void setDateConfirmation(LocalDateTime dateConfirmation) {
        this.dateConfirmation = dateConfirmation;
    }

    public OrigineLieu getOrigineLieu() {
        return origineLieu;
    }

    public void setOrigineLieu(OrigineLieu origineLieu) {
        this.origineLieu = origineLieu;
    }

    public Prestation getPrestation() {
        return prestation;
    }

    public void setPrestation(Prestation prestation) {
        this.prestation = prestation;
    }
}
