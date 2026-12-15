package sn.ucad.biblioapi.auteur;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class AuteurRepository {
    private final ConcurrentHashMap<Long, Auteur> donnees = new ConcurrentHashMap<>();
    private final AtomicLong compteur = new AtomicLong(0);

    public List<Auteur> findAll() {
        return List.copyOf(donnees.values());
    }

    public Optional<Auteur> findById(Long id) {
        return Optional.ofNullable(donnees.get(id));
    }

    public boolean existsById(Long id) {
        return donnees.containsKey(id);
    }

    public void deleteById(Long id) {
        donnees.remove(id);
    }

    public Auteur save(Auteur auteur) {
        Auteur aEnregistrer = auteur;
        if (auteur.id() == null) {
            aEnregistrer = auteur.avecId(compteur.incrementAndGet());
        }
        donnees.put(aEnregistrer.id(), aEnregistrer);
        return aEnregistrer;
    }
}