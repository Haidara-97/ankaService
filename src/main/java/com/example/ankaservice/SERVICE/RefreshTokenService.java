package com.example.ankaservice.SERVICE;

import com.example.ankaservice.REPOSITORY.RefreshTokenRepository;
import com.example.ankaservice.SECURITY.JwtService;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.security.MessageDigest;
import java.util.List;
import java.util.UUID;
import com.example.ankaservice.ENTITY.RefreshToken;
import com.example.ankaservice.ENTITY.Utilisateur;
import org.springframework.transaction.annotation.Transactional;


@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;

    public RefreshTokenService(
            RefreshTokenRepository refreshTokenRepository,
            JwtService jwtService
    ) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtService = jwtService;
    }
    private final SecureRandom secureRandom = new SecureRandom();

    public String genererRefreshToken() {

        byte[] octetsAleatoires = new byte[32];

        secureRandom.nextBytes(octetsAleatoires);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(octetsAleatoires);
    }

    public String calculerHash(String token) throws Exception {

        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        byte[] hash = digest.digest(token.getBytes(java.nio.charset.StandardCharsets.UTF_8));

        return Base64.getEncoder().encodeToString(hash);
    }

    public String genererTokenFamily() {
        return UUID.randomUUID().toString();
    }

    public LocalDateTime calculerDateExpiration() {
        return LocalDateTime.now().plusSeconds(
                jwtService.getRefreshExpiration() / 1000
        );
    }

    public String creerRefreshToken(Utilisateur utilisateur, String tokenFamily) throws Exception {

        String token = genererRefreshToken();

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUtilisateur(utilisateur);
        refreshToken.setTokenHash(calculerHash(token));
        refreshToken.setTokenFamily(tokenFamily);
        refreshToken.setDateCreation(LocalDateTime.now());
        refreshToken.setDateDerniereUtilisation(LocalDateTime.now());
        refreshToken.setDateExpiration(calculerDateExpiration());
        refreshToken.setEstRevoque(false);

        refreshTokenRepository.save(refreshToken);

        return token;
    }

    public RefreshToken rechercherParToken(String token) throws Exception {

        String hash = calculerHash(token);

        return refreshTokenRepository.findByTokenHash(hash)
                .orElse(null);
    }

    public boolean tokenEstValide(RefreshToken refreshToken) {

        return !refreshToken.isEstRevoque()
                && refreshToken.getDateExpiration().isAfter(LocalDateTime.now());
    }

    public void revoquerToken(RefreshToken refreshToken) {

        if (refreshToken.isEstRevoque()) {
            return;
        }

        refreshToken.setEstRevoque(true);
        refreshToken.setDateRevocation(LocalDateTime.now());

        refreshTokenRepository.save(refreshToken);
    }

    @Transactional
    public void revoquerFamille(String tokenFamily) {

        List<RefreshToken> tokens =
                refreshTokenRepository.findAllByTokenFamilyAndEstRevoqueFalse(tokenFamily);

        for (RefreshToken token : tokens) {
            revoquerToken(token);
        }
    }

    public void mettreAJourDerniereUtilisation(RefreshToken refreshToken) {

        refreshToken.setDateDerniereUtilisation(LocalDateTime.now());

        refreshTokenRepository.save(refreshToken);
    }

    @Transactional(rollbackFor = Exception.class)
    public String renouvelerToken(String tokenBrut) throws Exception {

        RefreshToken ancienToken = rechercherParTokenAvecVerrou(tokenBrut);

        if (ancienToken == null) {
            return null;
        }

        if (ancienToken.isEstRevoque()) {
            revoquerFamille(ancienToken.getTokenFamily());
            return null;
        }

        if (!tokenEstValide(ancienToken)) {
            return null;
        }

        String tokenFamily = ancienToken.getTokenFamily();

        ancienToken.setDateDerniereUtilisation(LocalDateTime.now());

        ancienToken.setEstRevoque(true);
        ancienToken.setDateRevocation(LocalDateTime.now());

        refreshTokenRepository.save(ancienToken);

        return creerRefreshToken(
                ancienToken.getUtilisateur(),
                tokenFamily
        );
    }


    @Transactional
    public RefreshToken rechercherParTokenAvecVerrou(String token) throws Exception {

        String hash = calculerHash(token);

        return refreshTokenRepository.findByTokenHashWithLock(hash)
                .orElse(null);
    }
}
