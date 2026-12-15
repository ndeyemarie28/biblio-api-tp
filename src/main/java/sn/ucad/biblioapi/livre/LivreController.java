package sn.ucad.biblioapi.livre;

import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/livres")
public class LivreController {
    private final LivreService service;

    public LivreController(LivreService service) { this.service = service; }

    @GetMapping
    public List<Livre> lister(@RequestParam(required = false) String titre) {
        return (titre == null) ? service.tous() : service.rechercher(titre);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livre> lire(@PathVariable Long id) {
        return service.parId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Livre> creer(@RequestBody Livre livre) {
        Livre cree = service.creer(livre);
        URI emplacement = URI.create("/api/livres/" + cree.id());
        return ResponseEntity.created(emplacement).body(cree);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livre> remplacer(@PathVariable Long id, @RequestBody Livre livre) {
        return service.remplacer(id, livre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        return service.supprimer(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}