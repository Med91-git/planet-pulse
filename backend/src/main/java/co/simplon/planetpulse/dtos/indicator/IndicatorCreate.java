package co.simplon.planetpulse.dtos.indicator;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

// Un "record", c'est une classe courte qui sert juste à transporter des données (ici : le JSON envoyé par le front pour créer un indicateur)
public record IndicatorCreate(
        // L'année est obligatoire, et doit être comprise entre 1900 et 2100 (sinon Spring renvoie une erreur 400)
        @NotNull(message = "Year is required")
        @Min(value = 1900, message = "Year must be at least 1900")
        @Max(value = 2100, message = "Year cannot exceed 2100")
        Integer year,

        // Optionnel (peut être null), mais si renseigné, doit être >= 0
        @PositiveOrZero(message = "CO2 emission must be positive")
        Double co2Emissions,

        // Idem : optionnel, mais >= 0 si présent
        @PositiveOrZero(message = "Renewable energy share must be positive")
        Double renewableEnergyShare,

        // Idem : optionnel, mais >= 0 si présent
        @PositiveOrZero(message = "Forest area must be positive")
        Double forestArea,

        // Idem : optionnel, mais >= 0 si présent
        @PositiveOrZero(message = "PM2.5 exposure must be positive")
        Double pm25Exposure
) {
        // Petite méthode helper : renvoie true si au moins 1 des 4 indicateurs n'est pas null
        public boolean hasAtLeastOneIndicator() {
                return co2Emissions != null || renewableEnergyShare != null || forestArea != null || pm25Exposure != null;
        }
}