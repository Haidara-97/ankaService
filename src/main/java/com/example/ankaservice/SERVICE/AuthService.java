package com.example.ankaservice.SERVICE;


import com.example.ankaservice.ENTITY.Utilisateur;
import com.example.ankaservice.ENUM.StatutUtilisateur;
import com.example.ankaservice.EXCEPTION.RefreshTokenException;
import com.example.ankaservice.REPOSITORY.UtilisateurRepository;
import com.example.ankaservice.SECURITY.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.ankaservice.DTO.Request.DTORequestConnexion;
import com.example.ankaservice.DTO.Response.DTOResponseConnexion;
import com.example.ankaservice.EXCEPTION.AuthentificationException;
import com.example.ankaservice.EXCEPTION.CompteBloqueException;
import com.example.ankaservice.DTO.Request.DTORequestRenouvellementToken;
import com.example.ankaservice.DTO.Response.DTOResponseRenouvellementToken;
import com.example.ankaservice.ENTITY.RefreshToken;

@Service
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    public AuthService(
            UtilisateurRepository utilisateurRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            RefreshTokenService refreshTokenService
    ) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }

    //Cette methode recherche l'utilisateur à partir de son identifiant (numeroTelephone ou email)

    public Utilisateur rechercherUtilisateur(String identifiant) {

        return utilisateurRepository
                .findByNumeroTelephoneOrEmail(identifiant, identifiant)
                .orElse(null);
    }

    //Cette méthode  permettra de déterminer si un utilisateur a le droit de se connecter en fonction de son statut

    public boolean compteAutorise(Utilisateur utilisateur) {

        return utilisateur.getStatutUtilisateur() != StatutUtilisateur.BLOQUE;
    }

    public boolean motDePasseValide(
            String motDePasseSaisi,
            Utilisateur utilisateur
    ) {

        return passwordEncoder.matches(
                motDePasseSaisi,
                utilisateur.getMotDePasse()
        );
    }

    public String creerSession(Utilisateur utilisateur) throws Exception {

        String tokenFamily = refreshTokenService.genererTokenFamily();

        return refreshTokenService.creerRefreshToken(
                utilisateur,
                tokenFamily
        );
    }

    public String genererAccessToken(Utilisateur utilisateur) throws Exception {

        return jwtService.genererAccessToken(utilisateur);
    }

    public Utilisateur verifierIdentifiant(String identifiant) {

        Utilisateur utilisateur = rechercherUtilisateur(identifiant);

        if (utilisateur == null) {
            throw new AuthentificationException(
                    "Identifiant ou mot de passe incorrect."
            );
        }

        return utilisateur;
    }

    public void verifierCompteAutorise(Utilisateur utilisateur) {

        if (!compteAutorise(utilisateur)) {
            throw new CompteBloqueException(
                    "Votre compte est bloqué."
            );
        }
    }

    public void verifierMotDePasse(
            String motDePasseSaisi,
            Utilisateur utilisateur
    ) {

        if (!motDePasseValide(motDePasseSaisi, utilisateur)) {
            throw new AuthentificationException(
                    "Identifiant ou mot de passe incorrect."
            );
        }
    }

    public DTOResponseConnexion connecter(
            DTORequestConnexion demande
    ) throws Exception {

        Utilisateur utilisateur = verifierIdentifiant(
                demande.getIdentifiant()
        );

        verifierCompteAutorise(utilisateur);

        verifierMotDePasse(
                demande.getMotDePasse(),
                utilisateur
        );

        String accessToken = genererAccessToken(utilisateur);

        String refreshToken = creerSession(utilisateur);

        return new DTOResponseConnexion(
                accessToken,
                refreshToken,
                "Bearer",
                utilisateur.isChangementMotDePasseObligatoire()
        );
    }

    public DTOResponseRenouvellementToken renouvelerSession(
            DTORequestRenouvellementToken demande
    ) throws Exception {

        String nouveauRefreshToken =
                refreshTokenService.renouvelerToken(demande.getRefreshToken());

        if (nouveauRefreshToken == null) {
            throw new RefreshTokenException(
                    "Refresh token invalide ou expiré."
            );
        }

        RefreshToken refreshToken =
                refreshTokenService.rechercherParToken(nouveauRefreshToken);

        Utilisateur utilisateur = refreshToken.getUtilisateur();

        String nouvelAccessToken = genererAccessToken(utilisateur);

        return new DTOResponseRenouvellementToken(
                nouvelAccessToken,
                nouveauRefreshToken,
                "Bearer"
        );
    }


}
