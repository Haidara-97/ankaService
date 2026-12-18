package com.example.ankaservice.DTO.Request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class DTORequestConfigurationQuota {
    @NotNull(message = "Le quota mensuel est obligatoire")
    @Min(value = 0, message = "Le quota mensuel ne peut pas être négatif")
    private Integer quotaMensuel;

    public @NotNull(message = "Le quota mensuel est obligatoire") @Min(value = 0, message = "Le quota mensuel ne peut pas être négatif") Integer getQuotaMensuel() {
        return quotaMensuel;
    }

    public void setQuotaMensuel(@NotNull(message = "Le quota mensuel est obligatoire") @Min(value = 0, message = "Le quota mensuel ne peut pas être négatif") Integer quotaMensuel) {
        this.quotaMensuel = quotaMensuel;
    }
}
