package co.simplon.planetpulse.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // Dit à JPA/Hibernate : "cette classe correspond à une table en base de données"
@Table(name = "t_indicators") // Nom exact de la table SQL
public class Indicator {

    @Id // Clé primaire de la table
    @GeneratedValue(strategy = GenerationType.IDENTITY) // La base génère l'ID toute seule (auto-incrément)
    @Column(name = "id_indicator") // Nom de la colonne ID en BDD
    private Long id;

    @Column(name = "country_id", nullable = false) // ID du pays concerné (obligatoire en BDD)
    private Long countryId;

    @Column(name = "year_indicator", nullable = false) // Année de la mesure (obligatoire en BDD)
    private Integer year;

    // Les colonnes suivantes sont optionnelles (peuvent être NULL en BDD si l'utilisateur n'a pas tout rempli)
    @Column(name = "co2_emission")
    private Double co2Emission;

    @Column(name = "renewable_energy_share")
    private Double renewableEnergyShare;

    @Column(name = "forest_area")
    private Double forestArea;

    @Column(name = "pm2_5_exposure")
    private Double pm25Exposure;

    // Constructeur vide obligatoire pour que JPA/Hibernate puisse instancier l'objet
    public Indicator() {
    }

    // Getters & Setters : permettent à Java/JPA de lire et modifier chaque champ proprement
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCountryId() {
        return countryId;
    }

    public void setCountryId(Long countryId) {
        this.countryId = countryId;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Double getCo2Emission() {
        return co2Emission;
    }

    public void setCo2Emission(Double co2Emission) {
        this.co2Emission = co2Emission;
    }

    public Double getRenewableEnergyShare() {
        return renewableEnergyShare;
    }

    public void setRenewableEnergyShare(Double renewableEnergyShare) {
        this.renewableEnergyShare = renewableEnergyShare;
    }

    public Double getForestArea() {
        return forestArea;
    }

    public void setForestArea(Double forestArea) {
        this.forestArea = forestArea;
    }

    public Double getPm25Exposure() {
        return pm25Exposure;
    }

    public void setPm25Exposure(Double pm25Exposure) {
        this.pm25Exposure = pm25Exposure;
    }
}