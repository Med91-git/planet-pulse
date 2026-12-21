package co.simplon.planetpulse.dtos.country;

import java.math.BigDecimal;

public record CountryView(
        Integer id,
        String isoCode,
        String commonName,
        String flagUrl,
        BigDecimal areaKm,
        Integer population,
        Integer subregionId
) {
}