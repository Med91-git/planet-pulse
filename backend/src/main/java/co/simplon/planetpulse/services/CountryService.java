package co.simplon.planetpulse.services;

import co.simplon.planetpulse.dtos.country.CountrySummaryView;
import co.simplon.planetpulse.dtos.country.CountryView;
import co.simplon.planetpulse.exceptions.ResourceNotFoundException;
import co.simplon.planetpulse.repositories.CountryRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CountryService {
    private final CountryRepository repository;

    public CountryService(CountryRepository repository){
        this.repository = repository;
    }

    public List<CountrySummaryView> getAll() {
        return repository.findAllProjectedByOrderByCommonNameAsc();
    }

    public CountryView get(String isoCode) {
        return repository.findProjectedByIsoCodeIgnoreCase(isoCode)
                .orElseThrow(() -> new ResourceNotFoundException());
    }

}