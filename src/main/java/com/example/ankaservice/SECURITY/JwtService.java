package com.example.ankaservice.SECURITY;

import com.example.ankaservice.ENTITY.Utilisateur;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import javax.crypto.SecretKey;
import java.util.Base64;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import com.example.ankaservice.ENTITY.Role;
import java.util.Date;
import java.util.List;
import com.nimbusds.jose.crypto.MACVerifier;

@Service
public class JwtService {

    private static final long JWT_EXPIRATION = 15 * 60 * 1000;

    @Value("${anka.security.jwt.secret}")
    private String jwtSecret;

    @Value("${anka.security.jwt.refresh-expiration}")
    private long refreshExpiration;

    // Cette méthode décode la clé secrète stockée en Base64
   // et la transforme en clé cryptographique HMAC-SHA256.
  // Cette clé sera utilisée pour signer et vérifier les Access Tokens JWT.

    private SecretKey getSigningKey() {

        byte[] keyBytes = Base64.getDecoder().decode(jwtSecret);

        return new javax.crypto.spec.SecretKeySpec(
                keyBytes,
                "HmacSHA256"
        );
    }

    public String genererAccessToken(Utilisateur utilisateur)
            throws Exception {

        // Récupération des rôles de l'utilisateur
        List<String> roles = utilisateur.getRoles()
                .stream()
                .map(Role::getNomRole)
                .toList();

// Définition de la date de création du jeton
        Date dateCreation = new Date();

// Définition de la date d'expiration après 15 minutes
        Date dateExpiration = new Date(
                dateCreation.getTime() + JWT_EXPIRATION
        );

        JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                .subject(utilisateur.getIdUtilisateur().toString())
                .claim("roles", roles)
                .issueTime(dateCreation)
                .expirationTime(dateExpiration)
                .build();
        JWSHeader header = new JWSHeader.Builder(JWSAlgorithm.HS256)
                .type(com.nimbusds.jose.JOSEObjectType.JWT)
                .build();
        SignedJWT signedJWT = new SignedJWT(header, claimsSet);
        signedJWT.sign(new MACSigner(getSigningKey().getEncoded()));

        return signedJWT.serialize();



    }

    // ette méthode devra notamment vérifier deux choses :
    //La signature cryptographique du jeton.
    //Sa date d'expiration.

    public boolean validerAccessToken(String token)  {

        try {

            //Cette instruction reconstitue l'objet SignedJWT à partir de la chaîne de caractères reçue

            SignedJWT signedJWT = SignedJWT.parse(token);
            //Cette condition vérifie que le JWT utilise bien l'algorithme HS256
            if (!signedJWT.getHeader().getAlgorithm().equals(JWSAlgorithm.HS256)) {
                return false;
            }

            //Ici nous créons un vérificateur utilisant notre clé secrète.
            // Il utilisera cette clé pour contrôler la signature du jeton

            MACVerifier verifier = new MACVerifier(
                    getSigningKey().getEncoded()
            );

            boolean signatureValide = signedJWT.verify(verifier);

            Date dateExpiration = signedJWT.getJWTClaimsSet()
                    .getExpirationTime();

            return signatureValide
                    && dateExpiration != null
                    && dateExpiration.after(new Date());


        }    catch (Exception e) {
        return false;
    }
        }



    public String getUserIdFromToken(String token) {

        try {
            SignedJWT signedJWT = SignedJWT.parse(token);

            return signedJWT.getJWTClaimsSet().getSubject();

        } catch (Exception e) {
            return null;
        }
    }

    public long getRefreshExpiration() {
        return refreshExpiration;
    }

}
