package com.example.ankaservice.SERVICE;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class GenerateurMotDePasseService {

    private static final String MAJUSCULES =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private static final String MINUSCULES =
            "abcdefghijklmnopqrstuvwxyz";

    private static final String CHIFFRES =
            "0123456789";

    private static final String SPECIAUX =
            "!@#$%&*";

    private static final String TOUS_CARACTERES =
            MAJUSCULES + MINUSCULES + CHIFFRES + SPECIAUX;

    private static final int LONGUEUR = 8;

    private final SecureRandom secureRandom = new SecureRandom();

    public String genererMotDePasse() {

        List<Character> caracteres = new ArrayList<>();

        caracteres.add(caractereAleatoire(MAJUSCULES));
        caracteres.add(caractereAleatoire(MINUSCULES));
        caracteres.add(caractereAleatoire(CHIFFRES));
        caracteres.add(caractereAleatoire(SPECIAUX));

        while (caracteres.size() < LONGUEUR) {
            caracteres.add(caractereAleatoire(TOUS_CARACTERES));
        }

        Collections.shuffle(caracteres, secureRandom);

        StringBuilder motDePasse = new StringBuilder();

        for (Character caractere : caracteres) {
            motDePasse.append(caractere);
        }

        return motDePasse.toString();
    }

    private char caractereAleatoire(String caracteres) {
        int index = secureRandom.nextInt(caracteres.length());
        return caracteres.charAt(index);
    }
}