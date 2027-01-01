package com.example.ankaservice.DTO.Response;

public class DTOResponseConnexion {

    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private boolean changementMotDePasseObligatoire;


    public DTOResponseConnexion(
            String accessToken,
            String refreshToken,
            String tokenType,
            boolean changementMotDePasseObligatoire
    ) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.tokenType = tokenType;
        this.changementMotDePasseObligatoire =
                changementMotDePasseObligatoire;
    }

    public String getAccessToken() {
        return accessToken;

    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public boolean isChangementMotDePasseObligatoire() {
        return changementMotDePasseObligatoire;
    }

    public String getTokenType() {
        return tokenType;


    }
}

