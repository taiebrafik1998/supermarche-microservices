-- Table des produits vendus par le supermarché.
-- Le stock, les fournisseurs, les prix d'achat et l'origine appartiennent à d'autres services.

CREATE TABLE produit (
    id                 BIGINT         GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ean                VARCHAR(13)    NOT NULL,
    nom                VARCHAR(255)   NOT NULL,
    marque             VARCHAR(100),
    categorie          VARCHAR(100)   NOT NULL,
    prix_vente         NUMERIC(10, 2) NOT NULL,
    taux_tva           NUMERIC(4, 2)  NOT NULL,
    vendu_au_poids     BOOLEAN        NOT NULL DEFAULT FALSE,
    actif              BOOLEAN        NOT NULL DEFAULT TRUE,
    date_creation      TIMESTAMPTZ    NOT NULL DEFAULT now(),
    date_modification  TIMESTAMPTZ    NOT NULL DEFAULT now(),

    CONSTRAINT uk_produit_ean UNIQUE (ean),
    CONSTRAINT ck_produit_ean_format CHECK (ean ~ '^[0-9]{13}$'),
    CONSTRAINT ck_produit_prix_positif CHECK (prix_vente > 0),
    CONSTRAINT ck_produit_taux_tva CHECK (taux_tva IN (2.10, 5.50, 10.00, 20.00))
);