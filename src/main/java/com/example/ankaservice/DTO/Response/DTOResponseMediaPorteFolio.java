package com.example.ankaservice.DTO.Response;

public class DTOResponseMediaPorteFolio {
    private Long idMedia;
    private String mediaType;
    private String mediaUrl;
    private Integer ordre;
    private Long idPorteFolio;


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

    public Long getIdPorteFolio() {
        return idPorteFolio;
    }

    public void setIdPorteFolio(Long idPorteFolio) {
        this.idPorteFolio = idPorteFolio;
    }
}
