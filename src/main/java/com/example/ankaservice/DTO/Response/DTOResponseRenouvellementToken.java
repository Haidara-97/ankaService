package com.example.ankaservice.DTO.Response;

public class DTOResponseRenouvellementToken {

    private String accessToken;
    private String refreshToken;
    private String tokenType;

    public DTOResponseRenouvellementToken(
            String accessToken,
            String refreshToken,
            String tokenType
    ) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.tokenType = tokenType;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public String getTokenType() {
        return tokenType;
    }
}
