package sn.ucad.biblioapi.livre;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository   // bean de la couche "données"
public class LivreRepository {

    private static final Logger log = LoggerFactory.getLogger(LivreRepository.class);

    // Map ISBN -> Livre, sûre entre plusieurs fils d'exécution (threads)
    private final Map<String, Livre> parIsbn = new ConcurrentHashMap<>();

    public LivreRepository() {
        log.info("1. Construction de LivreRepository");
    }

    @PostConstruct   // exécuté juste APRÈS la création du bean
    public void chargerExemples() {
        save(new Livre("978-2070360024", "L'Etranger", 1942));
        save(new Livre("978-2070413119", "Une si longue lettre", 1979));
        save(new Livre("978-2266111560", "Fondation", 1951));
        log.info("2. @PostConstruct : 3 livres charges");
    }

    @PreDestroy   // exécuté juste AVANT l'arrêt de l'application (étape 8)
    public void fermeture() {
        log.info("@PreDestroy : arret du depot LivreRepository");
    }

    public List<Livre> findAll() {
        return new ArrayList<>(parIsbn.values());
    }

    public Optional<Livre> findByIsbn(String isbn) {
        return Optional.ofNullable(parIsbn.get(isbn));
    }

    public Livre save(Livre livre) {
        parIsbn.put(livre.isbn(), livre);
        return livre;
    }
}