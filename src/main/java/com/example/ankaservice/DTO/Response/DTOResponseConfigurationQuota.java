package com.example.ankaservice.DTO.Response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DTOResponseConfigurationQuota {
    private Long idConfigurationQuota;

    private Integer quotaMensuel;

    private LocalDate dateDebutApplication;

    private LocalDate dateFinApplication;

    private LocalDateTime dateCreation;

    private LocalDateTime dateModification;


    public Long getIdConfigurationQuota() {
        return idConfigurationQuota;
    }

    public void setIdConfigurationQuota(Long idConfigurationQuota) {
        this.idConfigurationQuota = idConfigurationQuota;
    }

    public Integer getQuotaMensuel() {
        return quotaMensuel;
    }

    public void setQuotaMensuel(Integer quotaMensuel) {
        this.quotaMensuel = quotaMensuel;
    }

    public LocalDate getDateDebutApplication() {
        return dateDebutApplication;
    }

    public void setDateDebutApplication(LocalDate dateDebutApplication) {
        this.dateDebutApplication = dateDebutApplication;
    }

    public LocalDate getDateFinApplication() {
        return dateFinApplication;
    }

    public void setDateFinApplication(LocalDate dateFinApplication) {
        this.dateFinApplication = dateFinApplication;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public LocalDateTime getDateModification() {
        return dateModification;
    }

    public void setDateModification(LocalDateTime dateModification) {
        this.dateModification = dateModification;
    }
}
