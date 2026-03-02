# Guide de Configuration GitHub

Ce guide explique comment publier votre projet sur GitHub.

## Prérequis

1. Créer un compte sur [GitHub](https://github.com)
2. Installer Git sur votre machine:
   ```bash
   sudo apt-get install git
   ```

## Étapes pour Publier sur GitHub

### 1. Initialiser le Repository Git Local

Si ce n'est pas déjà fait:
```bash
cd projet_Bibliotheque2
git init
```

### 2. Créer un Repository sur GitHub

1. Allez sur [GitHub](https://github.com)
2. Cliquez sur "New repository" (Nouveau dépôt)
3. Nom du repository: `projet_Bibliotheque2`
4. Description: "Système de Gestion de Bibliothèque - Java + PostgreSQL"
5. Choisissez "Public" ou "Private"
6. Ne cochez pas "Initialize this repository with a README"
7. Cliquez sur "Create repository"

### 3. Connecter le Local au Remote

```bash
git remote add origin git@github.com:yangao-72/projet_Bibliotheque2.git
```

### 4. Ajouter les Fichiers et Commit

```bash
# Ajouter tous les fichiers
git add .

# Vérifier les fichiers ajoutés
git status

# Créer un commit
git commit -m "Initial commit - Système de Gestion de Bibliothèque

- Modèles: Person, Livre, Membre, Emprunt (POO: Héritage, Polymorphisme)
- DAO: Couche d'accès aux données PostgreSQL
- Menu: Interface interactive
- Base de données: Schéma PostgreSQL
- Documentation: README complet
- Script de compilation et exécution
"
```

### 5. Pousser vers GitHub

```bash
git push -u origin main
```

Entrez vos identifiants GitHub quand demandé.

## Commandes Git Utiles

### Vérifier l'état du repository
```bash
git status
```

### Ajouter des modifications
```bash
git add <fichier>
git add .  # Tous les fichiers
```

### Créer un commit
```bash
git commit -m "Description des modifications"
```

### Pousser les modifications
```bash
git push
```

### Récupérer les dernières modifications
```bash
git pull
```

### Voir l'historique
```bash
git log
```

## Structure des Branches

- **master** (ou main): Branche principale avec le code stable
## .gitignore Recommandé

Créez un fichier `.gitignore`:
```gitignore
# Fichiers compilés
bin/
*.class

# Répertoire lib (contient les JARs)
lib/

# Fichiers IDE
.idea/
*.iml
.vscode/

# Fichiers temporaires
*.tmp
*.log

# OS files
.DS_Store
Thumbs.db
```


## Résumé des Commandes

```bash
# Navigation vers le projet
cd ~/projet_Bibliotheque2

# Initialiser Git (si nécessaire)
git init

# Configurer Git (première fois uniquement)
git config --global user.name "Votre Nom"
git config --global user.email "votre@email.com"

# Ajouter les fichiers
git add .

# Commit
git commit -m "Version initiale du projet"

# Push vers GitHub
git remote add origin git@github.com:yangao-72/projet_Bibliotheque2.git
git push -u origin master
```

## Aide et Support

- Documentation Git: https://git-scm.com/doc
- Guide GitHub: https://docs.github.com/fr
- Tutoriel interactif: https://learngitbranching.js.org/

