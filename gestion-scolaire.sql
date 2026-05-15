USE gestion_scolaire;

CREATE TABLE IF NOT EXISTS scolaire (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    nom         VARCHAR(100) NOT NULL,
    adresse     VARCHAR(255),
    telephone   VARCHAR(20),
    email       VARCHAR(100),
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

SHOW TABLES;
SELECT * FROM pharmacie;