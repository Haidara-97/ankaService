package com.example.ankaservice.SERVICE;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void envoyerMotDePasseTemporaire(
            String destinataire,
            String prenom,
            String motDePasseTemporaire
    ) {

        String contenu =
                "Bonjour " + prenom + ",\n\n"
                        + "Votre compte administrateur AnKaService a été créé.\n\n"
                        + "Voici votre mot de passe temporaire : "
                        + motDePasseTemporaire + "\n\n"
                        + "Lors de votre première connexion, vous devrez "
                        + "obligatoirement modifier ce mot de passe.\n\n"
                        + "Cordialement,\n"
                        + "L'équipe AnKaService";

        envoyerEmail(
                destinataire,
                "Vos accès administrateur - AnKaService",
                contenu
        );
    }

    public void envoyerEmail(
            String destinataire,
            String sujet,
            String contenu
    ) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(destinataire);
        message.setSubject(sujet);
        message.setText(contenu);

        mailSender.send(message);
    }

}
