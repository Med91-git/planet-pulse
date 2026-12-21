package co.simplon.planetpulse.controllers;

import co.simplon.planetpulse.dtos.indicator.IndicatorCreate;
import co.simplon.planetpulse.dtos.indicator.IndicatorView;
import co.simplon.planetpulse.services.IndicatorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Dit à Spring : "ce fichier reçoit des requêtes HTTP et renvoie du JSON"
@RequestMapping("/countries") // Préfixe commun à toutes les routes de ce contrôleur
@CrossOrigin(origins = "http://localhost:5500") // Autorise ton front (sur ce port) à appeler l'API
public class IndicatorController {

    // Le contrôleur ne fait pas la logique métier lui-même : il délègue au service
    private final IndicatorService service;

    // Spring injecte automatiquement IndicatorService au démarrage
    public IndicatorController(IndicatorService service) {
        this.service = service;
    }

    // GET /countries/{countryId}/indicators -> récupère les indicateurs d'un pays
    @GetMapping("/{countryId}/indicators")
    public List<IndicatorView> getIndicators(@PathVariable Long countryId) {
        // @PathVariable récupère l'ID du pays directement dans l'URL
        return service.getByCountryId(countryId);
    }

    // POST /countries/{countryId}/indicators -> crée un nouvel indicateur pour ce pays
    @PostMapping("/{countryId}/indicators")
    @ResponseStatus(HttpStatus.CREATED) // Renvoie le code 201 (créé) si tout s'est bien passé
    public IndicatorView postIndicator(
            @PathVariable Long countryId, // ID du pays pris dans l'URL
            @RequestBody @Valid IndicatorCreate inputs // JSON envoyé par le front + vérifié par @Valid
    ) {
        return service.save(countryId, inputs);
    }

}