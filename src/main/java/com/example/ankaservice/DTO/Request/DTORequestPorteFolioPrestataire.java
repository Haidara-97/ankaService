package com.example.ankaservice.DTO.Request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class DTORequestPorteFolioPrestataire {

    @NotBlank(message = "Le titre est obligatoire.")
    @Size(max = 255, message = "Le titre ne doit pas dépasser 255 caractères.")


    private String title;

    private String description;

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
}
