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
