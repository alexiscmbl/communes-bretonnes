-- Script de création et de remplissage de la table USER pour la connexion à l'application

-- Alexis Cesmat-Belliard

-- On utilise la même BDD que les autres tables

USE bdSAE;

-- Création de la table USER

CREATE TABLE user (

    id INT AUTO_INCREMENT PRIMARY KEY,
    nomUtilisateur VARCHAR(100) NOT NULL,
    motDePasse VARCHAR(100) NOT NULL

);

-- On rajoute un compte administrateur par défaut

INSERT INTO user (nomUtilisateur, motDePasse)
VALUES ('admin', 'admin');