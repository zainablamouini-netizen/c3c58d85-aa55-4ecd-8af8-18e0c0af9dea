SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS bibliotheque;
USE bibliotheque;
DROP TABLE IF EXISTS livres;
CREATE TABLE livres (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titre VARCHAR(150) NOT NULL,
    auteur VARCHAR(100) NOT NULL,
    annee INT NOT NULL,
    disponible BOOLEAN NOT NULL DEFAULT TRUE
) DEFAULT CHARSET = utf8mb4;
INSERT INTO livres (titre, auteur, annee, disponible) VALUES
    ('L''Étranger', 'Albert Camus', 1942, TRUE),
    ('La Boîte à merveilles', 'Ahmed Sefrioui', 1954, TRUE),
    ('Le Petit Prince', 'Antoine de Saint-Exupéry', 1943, FALSE),
    ('La Peste', 'Albert Camus', 1947, TRUE),
    ('Clean Code', 'Robert C. Martin', 2008, TRUE);
