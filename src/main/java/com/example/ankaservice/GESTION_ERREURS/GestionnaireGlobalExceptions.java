package com.example.ankaservice.GESTION_ERREURS;
import com.example.ankaservice.EXCEPTION.AuthentificationException;
import com.example.ankaservice.EXCEPTION.CompteBloqueException;
import com.example.ankaservice.EXCEPTION.RefreshTokenException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.example.ankaservice.EXCEPTION.InscriptionException;
import org.springframework.dao.DataIntegrityViolationException;
import com.example.ankaservice.EXCEPTION.VerificationTelephoneException;
import com.example.ankaservice.EXCEPTION.DemandeException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;

@RestControllerAdvice
public class GestionnaireGlobalExceptions {

    @ExceptionHandler(AuthentificationException.class)
    public ResponseEntity<String> gererAuthentificationException(
            AuthentificationException exception
    ) {

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(exception.getMessage());
    }

    @ExceptionHandler(CompteBloqueException.class)
    public ResponseEntity<String> gererCompteBloqueException(
            CompteBloqueException exception
    ) {

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(exception.getMessage());
    }

    @ExceptionHandler(RefreshTokenException.class)
    public ResponseEntity<String> gererRefreshTokenException(
            RefreshTokenException exception
    ) {

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(exception.getMessage());
    }

    @ExceptionHandler(InscriptionException.class)
    public ResponseEntity<String> gererInscriptionException(
            InscriptionException exception
    ) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exception.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> gererViolationIntegrite(
            DataIntegrityViolationException exception
    ) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body("Certaines informations fournies sont déjà utilisées.");
    }

    @ExceptionHandler(VerificationTelephoneException.class)
    public ResponseEntity<String> gererVerificationTelephoneException(
            VerificationTelephoneException exception
    ) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exception.getMessage());
    }

    @ExceptionHandler(DemandeException.class)
    public ResponseEntity<String> gererDemandeException(
            DemandeException exception
    ) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> gererErreurValidation(
            MethodArgumentNotValidException exception
    ) {

        FieldError erreur = exception.getBindingResult().getFieldError();

        String message = erreur != null
                ? erreur.getDefaultMessage()
                : "Les informations fournies sont invalides.";

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(message);
    }

}
