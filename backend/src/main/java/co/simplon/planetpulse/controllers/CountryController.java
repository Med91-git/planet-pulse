package co.simplon.planetpulse.controllers;

import co.simplon.planetpulse.dtos.country.CountrySummaryView;
import co.simplon.planetpulse.dtos.country.CountryView;
import co.simplon.planetpulse.services.CountryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/countries")
@CrossOrigin("*")
public class CountryController {
    // Inject an instance of CountryService:
    // - Declare a field (final : good practice)
    // - A constructor with a type 'CountryService' as argument
    private final CountryService service;

    public CountryController(CountryService service){
        this.service = service;
    }

    @GetMapping
    public List<CountrySummaryView> getAll() {
        return service.getAll();
    }

    @GetMapping("/{isoCode}") // path variable
    public CountryView get(@PathVariable String isoCode) {
        return service.get(isoCode);
    }
}

