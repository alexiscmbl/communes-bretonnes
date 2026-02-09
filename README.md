# Communes Bretonnes

[![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![JavaFX](https://img.shields.io/badge/JavaFX-17-FF6600?logo=java)](https://openjfx.io/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?logo=docker&logoColor=white)](https://www.docker.com/)
[![Projet](https://img.shields.io/badge/Projet-2024-2ea043)](.)

Application desktop de visualisation et de gestion des données des communes bretonnes : connexion, inscription, visualisation de graphes (gares, aéroports, voisinage) et manipulation des données annuelles. Réalisée en Java (JavaFX) et MySQL, avec une architecture MVC.

---

## Installation et lancement (par étapes)

L’application ne tourne que **via Docker** (pas de lancement natif sans Docker).  
**Après un clone du dépôt** : seul Docker est nécessaire sur la machine (pas besoin d’installer Java ni JavaFX ; tout est dans l’image).

### Étape 1 : Installer Docker

- **Windows / macOS** : installer [Docker Desktop](https://docs.docker.com/get-docker/) (Docker Compose est inclus).
- **Linux** : installer [Docker Engine](https://docs.docker.com/engine/install/) et [Docker Compose](https://docs.docker.com/compose/install/).

Vérifier que Docker fonctionne :

```bash
docker --version
docker compose version
```

### Étape 2 : (Windows uniquement) Installer VcXsrv pour la fenêtre

Sur Windows, l’app s’affiche dans une fenêtre grâce à un serveur X.

1. Télécharger et installer [VcXsrv](https://sourceforge.net/projects/vcxsrv/).
2. Lancer **XLaunch** (menu Démarrer) : « Multiple windows » → « Start no client » → **cocher « Disable access control »** → Terminer.  
   Laisser XLaunch ouvert avant de lancer l’app.

*(Sous Linux, rien à faire : l’affichage utilise le display X11.)*

### Étape 3 : Construire l’image et lancer la base de données

Ouvrir un terminal dans le dossier du projet (`S2.01`), puis :

```bash
docker compose build app
docker compose up -d db
```

Attendre que la base soit prête (30 à 60 s au premier lancement). Pour vérifier :

```bash
docker compose ps
```

Le conteneur `communes-bretonnes-db` doit être « healthy ».

### Étape 4 : Lancer l’application

- **Windows** (PowerShell dans le dossier du projet) :  
  ```powershell
  .\run.ps1
  ```
- **Linux** :  
  ```bash
  chmod +x run.sh
  ./run.sh
  ```

La fenêtre de l’app s’ouvre. Se connecter avec **admin** / **admin**.

### Données

Au **premier** démarrage de la base (`docker compose up -d db`), les tables sont créées et les données des fichiers CSV du dossier **`Données/`** sont importées automatiquement (départements, communes, aéroports, gares, années, etc.). Aucune action manuelle n’est nécessaire.

### Connexion dans l’app

**Identifiant** : `admin`  
**Mot de passe** : `admin`

### Arrêter l’application

```bash
docker compose down
```

Pour supprimer aussi les données de la base :

```bash
docker compose down -v
```

---

## Construction du projet

### Architecture MVC

L’application est organisée en trois couches :

| Couche       | Rôle                          | Contenu dans le projet                    |
|-------------|-------------------------------|-------------------------------------------|
| **Model**   | Données et accès à la base    | `Javafx/src/model/` (entités, DAO)       |
| **View**    | Interface (écrans, styles)    | `Javafx/src/view/`, `Javafx/src/resources/` (FXML, CSS, images) |
| **Controller** | Logique et liaison vue / modèle | `Javafx/src/controller/` (contrôleurs FXML) |

### Structure des dossiers

```
communes-bretonnes/
├── run.ps1, run.sh              Lancement BDD + app (fenêtre X11 / VcXsrv)
├── docker-compose.yml          Services MySQL et application
├── scriptUser.sql              Création du compte utilisateur
├── 02-schema-et-import.sql     Schéma et import des données CSV
├── Données/                    Fichiers CSV sources
├── scripts/
│   └── gen_import_sql.py       Génération du script d’import SQL
└── Javafx/
    ├── src/                    Code source (controller, model, view, resources)
    ├── lib/                    Dépendances (MySQL, JavaFX)
    └── Dockerfile              Image application (fenêtre X11)
```

---

*Projet Communes Bretonnes — 2024*  
**Auteur** : Alexis Cesmat-Belliard
