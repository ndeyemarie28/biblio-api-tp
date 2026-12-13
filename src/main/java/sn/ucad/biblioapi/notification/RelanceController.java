package sn.ucad.biblioapi.notification;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/relances")
public class RelanceController {

    private final RelanceService service;

    public RelanceController(RelanceService service) {
        this.service = service;
    }

    @GetMapping("/essai")
    public String essai(@RequestParam String destinataire) {
        String canal = service.relancer(destinataire);
        return "Relance envoyee par " + canal;
    }
}