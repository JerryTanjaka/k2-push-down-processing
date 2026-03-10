CREATE DATABASE auto_part;

CREATE TYPE marque AS ENUM('KIA', 'HYUNDAI', 'DAEWOO');
CREATE TYPE modele AS ENUM('GETZ', 'PRIDE', 'LACETTI');

CREATE Table modele_voiture(
                               id SERIAL PRIMARY KEY,
                               marque marque
                                   modele modele,
)

CREATE TABLE piece_auto (
                            id SERIAL PRIMARY KEY,
                            id_modele_voiture INT NOT NULL REFERENCES modele_voiture(id),
                            numero_serie VARCHAR(255) NOT NULL,
                            prix NUMERIC(10,2)
);

CREATE TABLE vente (
                       id SERIAL PRIMARY KEY,
                       id_piece_auto INT NOT NULL REFERENCES piece_auto(id),
                       quantite INT NOT NULL
);