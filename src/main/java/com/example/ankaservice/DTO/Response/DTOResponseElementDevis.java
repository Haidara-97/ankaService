package com.example.ankaservice.DTO.Response;

public class DTOResponseElementDevis {
    private Long idElement;

    private String designationElement;

    private Integer quantite;

    private Double prixUnitaire;

    private Long devisId;


    public Long getIdElement() {
        return idElement;
    }

    public void setIdElement(Long idElement) {
        this.idElement = idElement;
    }

    public String getDesignationElement() {
        return designationElement;
    }

    public void setDesignationElement(String designationElement) {
        this.designationElement = designationElement;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public Double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(Double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public Long getDevisId() {
        return devisId;
    }

    public void setDevisId(Long devisId) {
        this.devisId = devisId;
    }
}
