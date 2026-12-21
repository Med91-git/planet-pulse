package co.simplon.planetpulse.repositories;

import co.simplon.planetpulse.dtos.country.CountrySummaryView;
import co.simplon.planetpulse.dtos.country.CountryView;
import co.simplon.planetpulse.entities.Country;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CountryRepository extends JpaRepository<Country, Integer> {

    List<CountrySummaryView> findAllProjectedByOrderByCommonNameAsc();
    Optional<CountryView> findProjectedByIsoCodeIgnoreCase(String isoCode);
}