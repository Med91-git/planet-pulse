package co.simplon.planetpulse.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "t_countries")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_country")
    private Integer id;

    @Column(name = "country_iso_code")
    private String isoCode;

    @Column(name = "country_common_name")
    private String commonName;

    @Column(name = "country_flag_url")
    private String flagUrl;

    @Column(name = "country_area_km")
    private BigDecimal areaKm;

    @Column(name = "country_population")
    private Integer population;

    @Column(name = "subregion_id")
    private Integer subregionId;

    public Country() {
    }

    public Integer getId() {
        return id;
    }

    public String getIsoCode() {
        return isoCode;
    }

    public String getCommonName() {
        return commonName;
    }

    public String getFlagUrl() {
        return flagUrl;
    }

    public BigDecimal getAreaKm() {
        return areaKm;
    }

    public Integer getPopulation() {
        return population;
    }

    public Integer getSubregionId() {
        return subregionId;
    }
}