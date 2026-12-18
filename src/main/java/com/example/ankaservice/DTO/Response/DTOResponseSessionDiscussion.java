package com.example.ankaservice.DTO.Response;

import com.example.ankaservice.ENUM.StatutSession;

import java.time.LocalDateTime;

public class DTOResponseSessionDiscussion {
    private Long idSession;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private StatutSession statutSession;
    private Long idPrestation;
    private Long idDiscussion;

    public Long getIdSession() {
        return idSession;
    }

    public void setIdSession(Long idSession) {
        this.idSession = idSession;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public StatutSession getStatutSession() {
        return statutSession;
    }

    public void setStatutSession(StatutSession statutSession) {
        this.statutSession = statutSession;
    }

    public Long getIdPrestation() {
        return idPrestation;
    }

    public void setIdPrestation(Long idPrestation) {
        this.idPrestation = idPrestation;
    }

    public Long getIdDiscussion() {
        return idDiscussion;
    }

    public void setIdDiscussion(Long idDiscussion) {
        this.idDiscussion = idDiscussion;
    }
}
