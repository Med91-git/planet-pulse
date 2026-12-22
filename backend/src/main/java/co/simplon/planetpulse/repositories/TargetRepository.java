package co.simplon.planetpulse.repositories;

import co.simplon.planetpulse.entities.Target;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository // Dit à Spring : "c'est la couche qui parle directement à la base de données"
// JpaRepository<Target, Long> te donne déjà save(), findById(), findAll(), deleteById()... sans écrire de SQL
public interface TargetRepository extends JpaRepository<Target, Long> {

    // Spring Data génère la requête tout seul grâce au nom de la méthode : récupère tous les targets d'un pays
    List<Target> findByCountryId(Long countryId);

    // Renvoie true s'il existe déjà une target pour ce pays ET cette année (utile pour bloquer les doublons)
    boolean existsByCountryIdAndYear(Long countryId, Integer year);
}