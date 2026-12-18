package com.example.ankaservice.SERVICE;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import java.nio.file.Path;
import java.nio.file.Paths;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Set;
import java.util.UUID;
import java.io.IOException;
import java.io.InputStream;


@Service
public class GestionFichierService {

    @Value("${anka.stockage.chemin}")
    private String cheminStockage;

    private static final String DOSSIER_PROFILS = "profils";
    private static final String DOSSIER_DOCUMENTS_PRESTATAIRES = "documents-prestataires";
    private static final String DOSSIER_PORTFOLIOS = "portfolios";
    private static final String DOSSIER_MESSAGES = "messages";
    private static final long TAILLE_MAX_PHOTO_PROFIL = 5 * 1024 * 1024;
    private static final long TAILLE_MAX_DOCUMENT = 10 * 1024 * 1024;
    private static final long TAILLE_MAX_PHOTO_PORTFOLIO = 10 * 1024 * 1024;
    private static final long TAILLE_MAX_VIDEO_PORTFOLIO = 50 * 1024 * 1024;
    private static final long TAILLE_MAX_PHOTO_MESSAGE = 10 * 1024 * 1024;
    private static final long TAILLE_MAX_VIDEO_MESSAGE = 50 * 1024 * 1024;
    private static final Set<String> FORMATS_PHOTO =
            Set.of("jpg", "jpeg", "png", "webp");

    private static final Set<String> FORMATS_VIDEO =
            Set.of("mp4");

    @PostConstruct
    public void initialiserDossiersStockage() throws IOException {

        Path racine = Paths.get(cheminStockage);

        Files.createDirectories(racine.resolve(DOSSIER_PROFILS));
        Files.createDirectories(racine.resolve(DOSSIER_DOCUMENTS_PRESTATAIRES));
        Files.createDirectories(racine.resolve(DOSSIER_PORTFOLIOS));
        Files.createDirectories(racine.resolve(DOSSIER_MESSAGES));
    }

    private void validerFichier(
            MultipartFile fichier,
            long tailleMax,
            Set<String> formatsAutorises) {

        if (fichier == null || fichier.isEmpty()) {
            throw new IllegalArgumentException("Le fichier est vide ou absent.");
        }

        if (fichier.getSize() > tailleMax) {
            throw new IllegalArgumentException("La taille du fichier dépasse la limite autorisée.");
        }

        String nomFichier = fichier.getOriginalFilename();

        if (nomFichier == null || !nomFichier.contains(".")) {
            throw new IllegalArgumentException("Le format du fichier est invalide.");
        }

        String extension = nomFichier.substring(
                nomFichier.lastIndexOf('.') + 1
        ).toLowerCase(Locale.ROOT);

        if (!formatsAutorises.contains(extension)) {
            throw new IllegalArgumentException("Le format du fichier n'est pas autorisé.");
        }
    }

    public void validerPhotoProfil(MultipartFile fichier) {
        validerFichier(fichier, TAILLE_MAX_PHOTO_PROFIL, FORMATS_PHOTO);
    }

    public void validerDocumentPrestataire(MultipartFile fichier) {
        validerFichier(fichier, TAILLE_MAX_DOCUMENT, FORMATS_PHOTO);
    }

    public void validerPhotoPortfolio(MultipartFile fichier) {
        validerFichier(fichier, TAILLE_MAX_PHOTO_PORTFOLIO, FORMATS_PHOTO);
    }

    public void validerVideoPortfolio(MultipartFile fichier) {
        validerFichier(fichier, TAILLE_MAX_VIDEO_PORTFOLIO, FORMATS_VIDEO);
    }

    public void validerPhotoMessage(MultipartFile fichier) {
        validerFichier(fichier, TAILLE_MAX_PHOTO_MESSAGE, FORMATS_PHOTO);
    }

    public void validerVideoMessage(MultipartFile fichier) {
        validerFichier(fichier, TAILLE_MAX_VIDEO_MESSAGE, FORMATS_VIDEO);
    }

    private Path genererCheminFichier(String dossier, MultipartFile fichier) {

        String nomOriginal = fichier.getOriginalFilename();

        String extension = nomOriginal.substring(
                nomOriginal.lastIndexOf('.') + 1
        ).toLowerCase(Locale.ROOT);

        String nouveauNom = UUID.randomUUID() + "." + extension;

        Path racine = Paths.get(cheminStockage).toAbsolutePath().normalize();

        Path cheminDossier = racine.resolve(dossier).normalize();

        Path cheminFichier = cheminDossier.resolve(nouveauNom).normalize();

        if (!cheminFichier.startsWith(cheminDossier)) {
            throw new IllegalArgumentException("Chemin de fichier non autorisé.");
        }

        return cheminFichier;
    }

    private String enregistrerFichier(MultipartFile fichier, String dossier)
            throws IOException {

        String nomOriginal = fichier.getOriginalFilename();

        String extension = nomOriginal.substring(
                nomOriginal.lastIndexOf('.') + 1
        ).toLowerCase(Locale.ROOT);

        if (!verifierSignature(fichier, extension)) {
            throw new IllegalArgumentException(
                    "Le contenu réel du fichier ne correspond pas à son extension."
            );
        }

        Path cheminFichier = genererCheminFichier(dossier, fichier);

        Files.createDirectories(cheminFichier.getParent());

        try (var contenu = fichier.getInputStream()) {
            Files.copy(contenu, cheminFichier);
        }

        return dossier + "/" + cheminFichier.getFileName();
    }

    public String enregistrerPhotoProfil(MultipartFile fichier) throws IOException {
        validerPhotoProfil(fichier);
        return enregistrerFichier(fichier, DOSSIER_PROFILS);
    }

    public String enregistrerDocumentPrestataire(MultipartFile fichier) throws IOException {
        validerDocumentPrestataire(fichier);
        return enregistrerFichier(fichier, DOSSIER_DOCUMENTS_PRESTATAIRES);
    }

    public String enregistrerPhotoPortfolio(MultipartFile fichier) throws IOException {
        validerPhotoPortfolio(fichier);
        return enregistrerFichier(fichier, DOSSIER_PORTFOLIOS);
    }

    public String enregistrerVideoPortfolio(MultipartFile fichier) throws IOException {
        validerVideoPortfolio(fichier);
        return enregistrerFichier(fichier, DOSSIER_PORTFOLIOS);
    }

    public String enregistrerPhotoMessage(MultipartFile fichier) throws IOException {
        validerPhotoMessage(fichier);
        return enregistrerFichier(fichier, DOSSIER_MESSAGES);
    }

    public String enregistrerVideoMessage(MultipartFile fichier) throws IOException {
        validerVideoMessage(fichier);
        return enregistrerFichier(fichier, DOSSIER_MESSAGES);
    }

    private boolean verifierSignature(MultipartFile fichier, String extension)
            throws IOException {

        byte[] entete;

        try (InputStream flux = fichier.getInputStream()) {
            entete = flux.readNBytes(12);
        }

        return switch (extension) {

            case "jpg", "jpeg" ->
                    entete.length >= 3
                            && (entete[0] & 0xFF) == 0xFF
                            && (entete[1] & 0xFF) == 0xD8
                            && (entete[2] & 0xFF) == 0xFF;

            case "png" ->
                    entete.length >= 8
                            && (entete[0] & 0xFF) == 0x89
                            && entete[1] == 0x50
                            && entete[2] == 0x4E
                            && entete[3] == 0x47
                            && entete[4] == 0x0D
                            && entete[5] == 0x0A
                            && entete[6] == 0x1A
                            && entete[7] == 0x0A;

            case "webp" ->
                    entete.length >= 12
                            && new String(entete, 0, 4, StandardCharsets.US_ASCII).equals("RIFF")
                            && new String(entete, 8, 4, StandardCharsets.US_ASCII).equals("WEBP");

            case "mp4" ->
                    entete.length >= 8
                            && new String(entete, 4, 4, StandardCharsets.US_ASCII).equals("ftyp");

            default -> false;
        };
    }

    public Path obtenirCheminFichier(String cheminRelatif) throws IOException {

        if (cheminRelatif == null || cheminRelatif.isBlank()) {
            throw new IllegalArgumentException("Chemin du fichier invalide.");
        }

        Path racine = Paths.get(cheminStockage).toRealPath();

        Path cheminDemande = Paths.get(cheminRelatif);

        if (cheminDemande.isAbsolute()) {
            throw new IllegalArgumentException("Un chemin relatif est obligatoire.");
        }

        Path cheminComplet = racine.resolve(cheminDemande).normalize();

        if (!cheminComplet.startsWith(racine)) {
            throw new IllegalArgumentException("Accès au fichier non autorisé.");
        }

        Path cheminReel = cheminComplet.toRealPath();

        if (!cheminReel.startsWith(racine)) {
            throw new IllegalArgumentException("Accès au fichier non autorisé.");
        }

        if (!Files.isRegularFile(cheminReel)) {
            throw new IllegalArgumentException("Le fichier demandé n'existe pas.");
        }

        return cheminReel;
    }

    public void supprimerFichier(String cheminRelatif) throws IOException {

        Path cheminFichier = obtenirCheminFichier(cheminRelatif);

        Files.delete(cheminFichier);
    }

    public boolean fichierExiste(String cheminRelatif) {

        try {
            obtenirCheminFichier(cheminRelatif);
            return true;

        } catch (IOException | IllegalArgumentException e) {
            return false;
        }
    }

}
