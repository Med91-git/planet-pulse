package co.simplon.planetpulse.services;

import co.simplon.planetpulse.dtos.target.TargetCreate;
import co.simplon.planetpulse.dtos.target.TargetView;
import co.simplon.planetpulse.entities.Target;
import co.simplon.planetpulse.repositories.TargetRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service // Dit à Spring : "c'est la couche métier" (où vivent les règles et vérifications)
@Transactional(readOnly = true) // Par défaut, les méthodes ne font que de la lecture (plus rapide et plus sûr)
public class TargetService {

    // Accès à la base de données via le repository
    private final TargetRepository repository;

    // Spring injecte automatiquement TargetRepository
    public TargetService(TargetRepository repository) {
        this.repository = repository;
    }

    // Récupère tous les targets d'un pays et les transforme en DTO d'affichage (TargetView)
    public List<TargetView> getByCountryId(Long countryId) {
        return repository.findByCountryId(countryId).stream()
                .map(this::toView) // Convertit chaque entité Target en TargetView
                .toList();
    }

    @Transactional // Autorise l'écriture en base pour cette méthode (annule tout si une erreur survient)
    public TargetView save(Long countryId, TargetCreate inputs) {
        // Règle 1 : l'utilisateur doit avoir rempli au moins un des 4 targets
        if (!inputs.hasAtLeastOneTarget()) {
            throw new IllegalArgumentException("At least one target value must be provided.");
        }

        // Règle 2 : interdit deux lignes pour le même pays et la même année -> renvoie 409 Conflict
        if (repository.existsByCountryIdAndYear(countryId, inputs.year())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An target already exists for country " + countryId + " and year " + inputs.year() + "."
            );
        }

        // Copie les données reçues du front vers l'entité JPA à enregistrer
        Target target = new Target();
        target.setCountryId(countryId);
        target.setYear(inputs.year());
        target.setCo2Emission(inputs.co2Emissions());
        target.setRenewableEnergyShare(inputs.renewableEnergyShare());
        target.setForestArea(inputs.forestArea());
        target.setPm25Exposure(inputs.pm25Exposure());

        // Sauvegarde en BDD (génère l'ID) puis renvoie la version prête pour le front
        Target saved = repository.save(target);
        return toView(saved);
    }

    @Transactional // Écriture en base : supprime un target par son ID
    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Traduit une entité BDD (Target) en objet de sortie (TargetView) pour ne pas exposer l'entité brute
    private TargetView toView(Target entity) {
        return new TargetView(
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