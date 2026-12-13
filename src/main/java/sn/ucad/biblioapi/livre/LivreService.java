package sn.ucad.biblioapi.livre;

import java.time.Year;
import java.util.Comparator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service   // bean de la couche "métier"
public class LivreService {

    private static final Logger log = LoggerFactory.getLogger(LivreService.class);
    private final LivreRepository depot;

    public LivreService(LivreRepository depot) {   // Spring INJECTE le dépôt
        this.depot = depot;
        log.info("3. Construction de LivreService (depot recu : {})", depot);
    }

    public List<Livre> tous() {
        return depot.findAll().stream()
                .sorted(Comparator.comparingInt(Livre::annee))   // du plus ancien au plus récent
                .toList();
    }

    public Livre ajouter(Livre livre) {
        if (livre.annee() > Year.now().getValue()) {
            throw new IllegalArgumentException("Annee future interdite : " + livre.annee());
        }
        return depot.save(livre);
    }
}