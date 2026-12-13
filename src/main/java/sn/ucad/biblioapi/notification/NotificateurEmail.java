package sn.ucad.biblioapi.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component   // bean
@Primary     // << LE préféré quand plusieurs Notificateur existent (étape 7)
public class NotificateurEmail implements Notificateur {

    private static final Logger log = LoggerFactory.getLogger(NotificateurEmail.class);

    @Override
    public String envoyer(String destinataire, String message) {
        log.info("EMAIL a {} : {}", destinataire, message);
        return "EMAIL";
    }
}