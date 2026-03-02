
echo "╔══════════════════════════════════════════════════════════════════╗"
echo "║             COMPILATION DU SYSTÈME DE GESTION DE BIBLIOTHÈQUE    ║"
echo "╚══════════════════════════════════════════════════════════════════╝"


if ! command -v java &> /dev/null; then
    echo "✗ Java n'est pas installé!"
    echo "Veuillez installer JDK 8 ou supérieur."
    exit 1
fi

if ! command -v javac &> /dev/null; then
    echo "✗ javac n'est pas installé!"
    echo "Veuillez installer JDK 8 ou supérieur."
    exit 1
fi

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$PROJECT_DIR"

echo ""
echo "Répertoire du projet: $PROJECT_DIR"
echo ""

if [ ! -d "bin" ]; then
    mkdir bin
    echo "✓ Répertoire bin créé"
fi

# Compilation
echo ""
echo "Compilation en cours..."
echo "───────────────────────────────────────────────────────────────────"

# Compiler tous les fichiers Java
javac -cp "lib/*:src" -d bin \
    src/main/BibliothequeApp.java \
    src/models/Person.java \
    src/models/Livre.java \
    src/models/Membre.java \
    src/models/Emprunt.java \
    src/dao/DBConnection.java \
    src/dao/LivreDAO.java \
    src/dao/MembreDAO.java \
    src/dao/EmpruntDAO.java \
    src/utils/Menu.java

# Vérifier si la compilation a réussi
if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Compilation réussie!"
    echo ""
    
    # Demander à l'utilisateur s'il veut exécuter l'application
    read -p "Voulez-vous lancer l'application? (O/N): " reponse
    
    if [ "$reponse" = "O" ] || [ "$reponse" = "o" ]; then
        echo ""
        echo "Lancement de l'application..."
        echo "───────────────────────────────────────────────────────────────────"
        
        # Exécuter l'application
        java -cp "lib/*:bin" main.BibliothequeApp
    else
        echo ""
        echo "Compilation terminée. Pour exécuter l'application, tapez:"
        echo "  java -cp \"lib/*:bin\" main.BibliothequeApp"
    fi
else
    echo ""
    echo "✗ Erreur lors de la compilation!"
    echo "Veuillez vérifier les erreurs ci-dessus."
    exit 1
fi

