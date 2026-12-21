package co.simplon.planetpulse.services;

import co.simplon.planetpulse.dtos.indicator.IndicatorCreate;
import co.simplon.planetpulse.dtos.indicator.IndicatorView;
import co.simplon.planetpulse.entities.Indicator;
import co.simplon.planetpulse.repositories.IndicatorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service // Dit à Spring : "c'est la couche métier" (où vivent les règles et vérifications)
@Transactional(readOnly = true) // Par défaut, les méthodes ne font que de la lecture (plus rapide et plus sûr)
public class IndicatorService {

    // Accès à la base de données via le repository
    private final IndicatorRepository repository;

    // Spring injecte automatiquement IndicatorRepository
    public IndicatorService(IndicatorRepository repository) {
        this.repository = repository;
    }

    // Récupère tous les indicateurs d'un pays et les transforme en DTO d'affichage (IndicatorView)
    public List<IndicatorView> getByCountryId(Long countryId) {
        return repository.findByCountryId(countryId).stream()
                .map(this::toView) // Convertit chaque entité Indicator en IndicatorView
                .toList();
    }

    @Transactional // Autorise l'écriture en base pour cette méthode (annule tout si une erreur survient)
    public IndicatorView save(Long countryId, IndicatorCreate inputs) {
        // Règle 1 : l'utilisateur doit avoir rempli au moins un des 4 indicateurs
        if (!inputs.hasAtLeastOneIndicator()) {
            throw new IllegalArgumentException("At least one indicator value must be provided.");
        }

        // Règle 2 : interdit deux lignes pour le même pays et la même année -> renvoie 409 Conflict
        if (repository.existsByCountryIdAndYear(countryId, inputs.year())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An indicator already exists for country " + countryId + " and year " + inputs.year() + "."
            );
        }

        // Copie les données reçues du front vers l'entité JPA à enregistrer
        Indicator indicator = new Indicator();
        indicator.setCountryId(countryId);
        indicator.setYear(inputs.year());
        indicator.setCo2Emission(inputs.co2Emissions());
        indicator.setRenewableEnergyShare(inputs.renewableEnergyShare());
        indicator.setForestArea(inputs.forestArea());
        indicator.setPm25Exposure(inputs.pm25Exposure());

        // Sauvegarde en BDD (génère l'ID) puis renvoie la version prête pour le front
        Indicator saved = repository.save(indicator);
        return toView(saved);
    }

    @Transactional // Écriture en base : supprime un indicateur par son ID
    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Traduit une entité BDD (Indicator) en objet de sortie (IndicatorView) pour ne pas exposer l'entité brute
    private IndicatorView toView(Indicator entity) {
        return new IndicatorView(
                entity.getId(),
                entity.getCountryId(),
                entity.getYear(),
                entity.getCo2Emission(),
                entity.getRenewableEnergyShare(),
                entity.getForestArea(),
                entity.getPm25Exposure()
        );
    }
}