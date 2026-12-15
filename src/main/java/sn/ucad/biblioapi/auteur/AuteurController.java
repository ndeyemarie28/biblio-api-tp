package sn.ucad.biblioapi.auteur;

import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auteurs")
public class AuteurController {
    private final AuteurService service;

    public AuteurController(AuteurService service) { this.service = service; }

    @GetMapping
    public List<Auteur> lister(@RequestParam(required = false) String nationalite) {
        return (nationalite == null) ? service.tous() : service.parNationalite(nationalite);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Auteur> lire(@PathVariable Long id) {
        return service.parId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Auteur> creer(@RequestBody Auteur auteur) {
        Auteur cree = service.creer(auteur);
        URI emplacement = URI.create("/api/auteurs/" + cree.id());
        return ResponseEntity.created(emplacement).body(cree);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Auteur> remplacer(@PathVariable Long id, @RequestBody Auteur auteur) {
        return service.remplacer(id, auteur)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Auteur> changerNom(@PathVariable Long id, @RequestBody ChangementNom corps) {
        return service.changerNom(id, corps.nom())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        return service.supprimer(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    public record ChangementNom(String nom) {}
}