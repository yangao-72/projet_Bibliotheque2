# Système de Gestion de Bibliothèque

## Description

Ce projet est une application de gestion de bibliothèque développée en Java avec une base de données PostgreSQL. Elle implémente les concepts de la programmation orientée objet (POO) et offre une interface interactive en ligne de commande.

## Fonctionnalités

### 1. Gestion des Livres
- Ajouter, modifier et supprimer des livres
- Rechercher par titre, auteur ou catégorie
- Afficher les livres disponibles
- Suivre le nombre d'exemplaires

### 2. Gestion des Membres
- Inscrire de nouveaux membres
- Modifier les informations des membres
- Désactiver des membres
- Rechercher des membres par nom

### 3. Gestion des Emprunts
- Enregistrer des emprunts
- Traiter les retours de livres
- Calculer automatiquement les pénalités
- Historique des emprunts par membre

### 4. Système de Recherche
- Recherche par titre
- Recherche par auteur
- Recherche par catégorie

### 5. Gestion des Retards et Pénalités
- Détection automatique des retards
- Calcul des pénalités (100 CFA/jour de retard)
- Affichage des emprunts en retard

##  Architecture du Projet

```
projet_Bibliotheque2/
├── src/
│   ├── main/
│   │   └── BibliothequeApp.java       # Point d'entrée de l'application
│   ├── models/
│   │   ├── Person.java               # Classe abstraite (Héritage)
│   │   ├── Livre.java                # Classe Livre (Héritage de Person)
│   │   ├── Membre.java                # Classe Membre (Héritage de Person)
│   │   └── Emprunt.java              # Classe Emprunt
│   ├── dao/
│   │   ├── DBConnection.java         # Gestion des connexions DB
│   │   ├── LivreDAO.java             # Data Access Object pour les livres
│   │   ├── MembreDAO.java            # Data Access Object pour les membres
│   │   └── EmpruntDAO.java           # Data Access Object pour les emprunts
│   └── utils/
│       └── Menu.java                 # Interface utilisateur interactive
├── database/
│   └── schema.sql                    # Schéma de la base de données
├── lib/
│   └── postgresql-42.x.x.jar        # Driver JDBC PostgreSQL
├── README.md                          # Ce fichier
└── build.xml                          # Configuration Ant (optionnel)
```

##  Technologies Utilisées

- **Language:** Java (POO)
- **Base de données:** PostgreSQL
- **Driver JDBC:** PostgreSQL JDBC Driver
- **Interface:** Console (CLI)

## Concepts POO Implémentés

### 1. Encapsulation
- Tous les attributs sont privés (`private`)
- Accès via des getters et setters publics
- Protection des données

### 2. Héritage
- Classe abstraite `Person` comme classe de base
- `Livre` et `Membre` héritent de `Person`
- Réutilisation du code

### 3. Polymorphisme
- Méthode abstraite `afficherDetails()` implémentée différemment dans chaque classe
- Utilisation de `@Override` pour spécialiser le comportement

### 4. Collections
- Utilisation de `ArrayList` pour stocker les objets
- Structures de données dynamiques
- Opérations de recherche et filtrage

## Installation et Configuration

### Prérequis

1. **Java Development Kit (JDK)** version 8 ou supérieure
2. **PostgreSQL** installé et en cours d'exécution

### Étape 1: Installation de PostgreSQL

```bash
# Sur Ubuntu/Debian
sudo apt-get update
sudo apt-get install postgresql postgresql-contrib

# Démarrer le service PostgreSQL
sudo service postgresql start

# Se connecter en tant qu'utilisateur postgres
sudo -i -u postgres
```

### Étape 2: Création de la Base de Données

```sql
-- Se connecter à PostgreSQL
psql -U postgres

-- Créer la base de données
CREATE DATABASE bibliotheque;

-- Se connecter à la nouvelle base de données
\c bibliotheque

-- Exécuter le script de création des tables
\i /chemin/vers/projet_Bibliotheque2/database/schema.sql
```

### Étape 3: Configuration du Driver JDBC

Télécharger le driver PostgreSQL JDBC depuis:
https://jdbc.postgresql.org/download/

Placer le fichier JAR dans le répertoire `lib/`

### Étape 4: Compilation et Exécution

#### Option A: Compilation manuelle

```bash
# Se placer à la racine du projet
cd projet_Bibliotheque2

# Compiler le code source
javac -cp "lib/*:src" -d bin src/main/BibliothequeApp.java src/models/*.java src/dao/*.java src/utils/*.java

# Exécuter l'application
java -cp "lib/*:bin" main.BibliothequeApp
```

#### Option B: Avec un script (recommandé)

```bash
# Rendre le script exécutable
chmod +x compile_and_run.sh

# Exécuter
./compile_and_run.sh
```

##  Guide d'Utilisation

### Menu Principal

```
╔════════════════════════════════════════════════════════════╗
║           GESTION DE BIBLIOTHÈQUE - MENU PRINCIPAL         ║
╠════════════════════════════════════════════════════════════╣
║  1. Gestion des Livres                                  ║
║  2. Gestion des Membres                                 ║
║  3. Gestion des Emprunts                                ║
║  4. Recherche de Livres                                ║
║  5. Gestion des Retards et Pénalités                  ║
║  6. Afficher les Statistiques                          ║
║  0. Quitter                                             ║
╚════════════════════════════════════════════════════════════╝
```

### Exemples d'Opérations

#### Ajouter un Livre
```
Gestion des Livres > Ajouter un livre
Titre: Le Petit Prince
Auteur: Antoine de Saint-Exupéry
Catégorie: Littérature
Nombre d'exemplaires: 5
```

#### Inscrire un Membre
```
Gestion des Membres > Inscrire un nouveau membre
Nom: Dupont
Prénom: Jean
Email: jean.dupont@email.com
```

#### Enregistrer un Emprunt
```
Gestion des Emprunts > Enregistrer un emprunt
ID du membre: 1
ID du livre: 1
```

#### Rechercher un Livre
```
Recherche de Livres > Rechercher par titre
Titre à rechercher: Harry
```

## ⚙️ Configuration de la Connexion

Modifier les paramètres de connexion dans `src/dao/DBConnection.java`:

```java
private static final String URL = "jdbc:postgresql://localhost:5432/bibliotheque";
private static final String USER = "postgres";
private static final String PASSWORD = "votre_mot_de_passe";
```

##  Structure de la Base de Données

### Table `membres`
| Colonne | Type | Description |
|---------|------|-------------|
| id | SERIAL | Identifiant unique |
| nom | VARCHAR(100) | Nom de famille |
| prenom | VARCHAR(100) | Prénom |
| email | VARCHAR(150) | Email unique |
| date_adhesion | DATE | Date d'inscription |
| actif | BOOLEAN | Statut du membre |

### Table `livres`
| Colonne | Type | Description |
|---------|------|-------------|
| id | SERIAL | Identifiant unique |
| titre | VARCHAR(200) | Titre du livre |
| auteur | VARCHAR(150) | Auteur du livre |
| categorie | VARCHAR(100) | Catégorie/Genre |
| nombre_exemplaires | INTEGER | Nombre total |
| disponibles | INTEGER | Nombre disponible |

### Table `emprunts`
| Colonne | Type | Description |
|---------|------|-------------|
| id | SERIAL | Identifiant unique |
| membre_id | INTEGER | Référence membre |
| livre_id | INTEGER | Référence livre |
| date_emprunt | DATE | Date d'emprunt |
| date_retour_prevue | DATE | Date prévue retour |
| date_retour_effective | DATE | Date retour effective |
| penalite | DECIMAL | Montant pénalité |
| statut | VARCHAR(20) | Statut emprunt |

## Règles de Gestion

- **Durée d'emprunt:** 14 jours
- **Pénalité:** 100 CFA par jour de retard
- **Emprunts maximum par membre:** 3 livres simultanés
- **Suppression:** Soft delete (désactivation) pour les membres

##  Maintenance

### Sauvegarde de la Base de Données

```bash
pg_dump -U postgres bibliotheque > backup_bibliotheque.sql
```

### Restauration

```bash
psql -U postgres bibliotheque < backup_bibliotheque.sql
```

## 👥 Auteurs

- Développé dans le cadre d'un projet académique POO

## Licence

Ce projet est à usage éducatif.

## 🔗 Lien GitHub

[À compléter après la publication du projet]

---

**Note:** Assurez-vous d'avoir correctement configuré PostgreSQL et exécuté le script `schema.sql` avant de lancer l'application.

