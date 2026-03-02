-- Database Schema for Library Management System
-- PostgreSQL Database

-- Create database
-- CREATE DATABASE bibliotheque;

-- Connect to database before running these commands
-- \c bibliotheque;

-- Drop tables if they exist (in correct order due to foreign keys)
DROP TABLE IF EXISTS emprunts CASCADE;
DROP TABLE IF EXISTS livres CASCADE;
DROP TABLE IF EXISTS membres CASCADE;

-- Create Membres table
CREATE TABLE membres (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    date_adhesion DATE NOT NULL DEFAULT CURRENT_DATE,
    actif BOOLEAN DEFAULT TRUE,
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Livres table
CREATE TABLE livres (
    id SERIAL PRIMARY KEY,
    titre VARCHAR(200) NOT NULL,
    auteur VARCHAR(150) NOT NULL,
    categorie VARCHAR(100) NOT NULL,
    nombre_exemplaires INTEGER NOT NULL DEFAULT 1,
    disponibles INTEGER NOT NULL DEFAULT 1,
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Emprunts table
CREATE TABLE emprunts (
    id SERIAL PRIMARY KEY,
    membre_id INTEGER NOT NULL REFERENCES membres(id) ON DELETE CASCADE,
    livre_id INTEGER NOT NULL REFERENCES livres(id) ON DELETE CASCADE,
    date_emprunt DATE NOT NULL DEFAULT CURRENT_DATE,
    date_retour_prevue DATE NOT NULL,
    date_retour_effective DATE,
    penalite DECIMAL(10,2) DEFAULT 0.00,
    statut VARCHAR(20) DEFAULT 'ACTIF',
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create indexes for better search performance
CREATE INDEX idx_livres_titre ON livres(titre);
CREATE INDEX idx_livres_auteur ON livres(auteur);
CREATE INDEX idx_livres_categorie ON livres(categorie);
CREATE INDEX idx_membres_nom ON membres(nom);
CREATE INDEX idx_emprunts_membre_id ON emprunts(membre_id);
CREATE INDEX idx_emprunts_livre_id ON emprunts(livre_id);
CREATE INDEX idx_emprunts_statut ON emprunts(statut);

-- Insert sample data for testing

-- Sample members
INSERT INTO membres (nom, prenom, email, date_adhesion) VALUES
('Dupont', 'Jean', 'jean.dupont@email.com', '2024-01-15'),
('Martin', 'Marie', 'marie.martin@email.com', '2024-02-20'),
('Bernard', 'Pierre', 'pierre.bernard@email.com', '2024-03-10');

-- Sample books
INSERT INTO livres (titre, auteur, categorie, nombre_exemplaires, disponibles) VALUES
('Le Petit Prince', 'Antoine de Saint-Exupéry', 'Littérature', 5, 3),
('1984', 'George Orwell', 'Science-Fiction', 3, 2),
('Les Misérables', 'Victor Hugo', 'Littérature', 4, 4),
('Harry Potter à l\'école des sorciers', 'J.K. Rowling', 'Fantaisie', 6, 5),
('L\'Algorithme de la Victoire', 'Jean Coding', 'Informatique', 2, 2);

-- Sample borrowings
INSERT INTO emprunts (membre_id, livre_id, date_emprunt, date_retour_prevue) VALUES
(1, 1, '2024-11-01', '2024-11-15'),
(2, 2, '2024-11-10', '2024-11-24'),
(1, 3, '2024-11-15', '2024-11-29');

-- Verify data
SELECT * FROM membres;
SELECT * FROM livres;
SELECT * FROM emprunts;

