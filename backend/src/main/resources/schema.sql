DROP TABLE IF EXISTS t_targets;
DROP TABLE IF EXISTS t_indicators;
DROP TABLE IF EXISTS t_countries;
DROP TABLE IF EXISTS t_subregions;
DROP TABLE IF EXISTS t_regions;

CREATE TABLE t_regions(
   id_region INTEGER GENERATED ALWAYS AS IDENTITY, --surrogate key
   region_name VARCHAR(9) NOT NULL, -- natural key
   CONSTRAINT t_regions_pk PRIMARY KEY(id_region) -- primary key
);
CREATE UNIQUE INDEX t_regions_region_name_uk ON t_regions(upper(region_name)); -- Case sensitive unique constraint index

CREATE TABLE t_subregions(
   id_subregion INTEGER GENERATED ALWAYS AS IDENTITY, --surrogate key
   subregion_name VARCHAR(25) NOT NULL, -- natural key
   region_id INTEGER NOT NULL,
   CONSTRAINT t_subregion_pk PRIMARY KEY(id_subregion), -- primary key
   CONSTRAINT t_subregion_fk FOREIGN KEY(region_id) REFERENCES t_regions(id_region) -- foreign key
);
CREATE UNIQUE INDEX t_subregion_subregion_name_uk ON t_subregions(upper(subregion_name)); -- Case sensitive unique constraint index

CREATE TABLE t_countries(
   id_country INTEGER GENERATED ALWAYS AS IDENTITY, --surrogate key
   country_iso_code CHAR(2)NOT NULL, -- natural key
   country_common_name VARCHAR(50) NOT NULL,
   country_flag_url VARCHAR(255) UNIQUE NOT NULL,
   country_area_km DECIMAL(10,2) NOT NULL,
   country_population INTEGER NOT NULL,
   subregion_id INTEGER NOT NULL,
   CONSTRAINT t_countries_pk PRIMARY KEY(id_country), -- primary key
   CONSTRAINT t_countries_fk FOREIGN KEY(subregion_id) REFERENCES t_subregions(id_subregion) -- foreign key
);
CREATE UNIQUE INDEX t_countries_iso_code_uk ON t_countries(upper(country_iso_code)); -- Case sensitive unique constraint index
CREATE UNIQUE INDEX t_countries_common_name_uk ON t_countries(upper(country_common_name)); -- Case sensitive unique constraint index

CREATE TABLE t_indicators (
    id_indicator INTEGER GENERATED ALWAYS AS IDENTITY,
    country_id INTEGER NOT NULL,
    year_indicator INTEGER NOT NULL,
    co2_emission INTEGER,
    renewable_energy_share DECIMAL(4,1),
    forest_area DECIMAL(4,1),
    pm2_5_exposure DECIMAL(5,2),

    CONSTRAINT t_indicators_pk PRIMARY KEY (id_indicator),
    CONSTRAINT t_indicators_country_year_uk UNIQUE (country_id, year_indicator),
    CONSTRAINT t_indicators_fk FOREIGN KEY (country_id) REFERENCES t_countries(id_country)
);


CREATE TABLE t_targets (
                           id_target INTEGER GENERATED ALWAYS AS IDENTITY,
                           country_id  INT NOT NULL,
                           year_target INT NOT NULL,
                           co2_emission INT,
                           renewable_energy_share DECIMAL(4,1), -- Percentage (0.0 to 100.0): 4 digits total to allow 100.0% with 1 decimal precision
                           forest_area DECIMAL(4,1),            -- Percentage of land area (0.0 to 100.0): allows up to 100.0% with 1 decimal precision
                           pm2_5_exposure DECIMAL(5,2),         -- Concentration in µg/m³ (up to 999.99): allows values over 100 with 2 decimal precision
    -- Technical primary key
                           CONSTRAINT t_targets_pk
                               PRIMARY KEY (id_target),

    --Business identifier : a country by year (secondary key)
                           CONSTRAINT uq_targets_country_year
                               UNIQUE (country_id , year_target),

    -- Add constraint foreign key
                           CONSTRAINT t_country_fk FOREIGN KEY(country_id) REFERENCES t_countries(id_country)

);
