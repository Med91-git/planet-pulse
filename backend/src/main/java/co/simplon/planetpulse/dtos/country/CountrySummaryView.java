package co.simplon.planetpulse.dtos.country;

public record CountrySummaryView(
        Integer id,
        String isoCode,
        String commonName,
        String flagUrl
) {
}