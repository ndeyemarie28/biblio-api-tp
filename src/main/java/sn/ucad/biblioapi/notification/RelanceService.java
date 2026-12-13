package sn.ucad.biblioapi.notification;

import org.springframework.stereotype.Service;

@Service
public class RelanceService {

    private final Notificateur notificateur;

    // Spring injecte le Notificateur. Comme il y en a 2, il prend celui marqué @Primary (Email).
    public RelanceService(Notificateur notificateur) {
        this.notificateur = notificateur;
    }

    public String relancer(String destinataire) {
        return notificateur.envoyer(destinataire, "Votre livre est a rendre demain.");
    }
}