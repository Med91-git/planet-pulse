package co.simplon.planetpulse.controllers;

import co.simplon.planetpulse.dtos.target.TargetCreate;
import co.simplon.planetpulse.dtos.target.TargetView;
import co.simplon.planetpulse.services.TargetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Dit à Spring : "ce fichier reçoit des requêtes HTTP et renvoie du JSON"
@RequestMapping("/countries") // Préfixe commun à toutes les routes de ce contrôleur
@CrossOrigin("*") // Autorise ton front (sur ce port) à appeler l'API
public class TargetController {

    // Le contrôleur ne fait pas la logique métier lui-même : il délègue au service
    private final TargetService service;

    // Spring injecte automatiquement TargetService au démarrage
    public TargetController(TargetService service) {
        this.service = service;
    }

    // GET /countries/{countryId}/targets -> récupère les indicateurs d'un pays
    @GetMapping("/{countryId}/targets")
    public List<TargetView> getTargets(@PathVariable Long countryId) {
        // @PathVariable récupère l'ID du pays directement dans l'URL
        return service.getByCountryId(countryId);
    }

    // POST /countries/{countryId}/targets -> crée un nouvel indicateur pour ce pays
    @PostMapping("/{countryId}/targets")
    @ResponseStatus(HttpStatus.CREATED) // Renvoie le code 201 (créé) si tout s'est bien passé
    public TargetView postTarget(
            @PathVariable Long countryId, // ID du pays pris dans l'URL
            @RequestBody @Valid TargetCreate inputs // JSON envoyé par le front + vérifié par @Valid
    ) {
        return service.save(countryId, inputs);
    }

}