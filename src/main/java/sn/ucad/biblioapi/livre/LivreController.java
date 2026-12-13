package sn.ucad.biblioapi.livre;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/livres")   // préfixe commun à toutes les routes de cette classe
public class LivreController {

    private static final Logger log = LoggerFactory.getLogger(LivreController.class);
    private final LivreService service;

    public LivreController(LivreService service) {   // Spring INJECTE le service
        this.service = service;
        log.info("4. Construction de LivreController");
    }

    @GetMapping            // GET /api/livres  (pas de chemin en plus = le préfixe seul)
    public List<Livre> tous() {
        return service.tous();
    }

    @GetMapping("/instance")   // GET /api/livres/instance  (étape 4)
    public String instance() {
        return "LivreService n°" + Integer.toHexString(System.identityHashCode(service));
    }
}