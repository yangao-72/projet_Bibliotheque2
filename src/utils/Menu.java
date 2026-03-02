package utils;

import models.Livre;
import models.Membre;
import models.Emprunt;
import dao.LivreDAO;
import dao.MembreDAO;
import dao.EmpruntDAO;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Menu {
    private static Scanner scanner = new Scanner(System.in);
    



    public static void afficherMenuPrincipal() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║           GESTION DE BIBLIOTHÈQUE - MENU PRINCIPAL         ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Gestion des Livres                                  ║");
            System.out.println("║  2. Gestion des Membres                                 ║");
            System.out.println("║  3. Gestion des Emprunts                                ║");
            System.out.println("║  4. Recherche de Livres                                ║");
            System.out.println("║  5. Gestion des Retards et Pénalités                  ║");
            System.out.println("║  6. Afficher les Statistiques                          ║");
            System.out.println("║  0. Quitter                                             ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
            System.out.print("Votre choix: ");
            
            int choix = lireEntier();
            if (choix == 0) {
                System.out.println("\nMerci d'avoir utilisé notre système de gestion de bibliothèque!");
                System.out.println("Au revoir!");
                break;
            }
            
            switch (choix) {
                case 1:
                    menuGestionLivres();
                    break;
                case 2:
                    menuGestionMembres();
                    break;
                case 3:
                    menuGestionEmprunts();
                    break;
                case 4:
                    menuRechercheLivres();
                    break;
                case 5:
                    menuRetardsEtPenalites();
                    break;
                case 6:
                    afficherStatistiques();
                    break;
                default:
                    System.out.println(" Choix invalide! Veuillez réessayer.");
            }
        }
    }
    
    private static void menuGestionLivres() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║              GESTION DES LIVRES                          ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Ajouter un livre                                       ║");
            System.out.println("║  2. Modifier un livre                                      ║");
            System.out.println("║  3. Supprimer un livre                                     ║");
            System.out.println("║  4. Afficher tous les livres                               ║");
            System.out.println("║  5. Afficher les livres disponibles                        ║");
            System.out.println("║  0. Retour au menu principal                               ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
            System.out.print("Votre choix: ");
            
            int choix = lireEntier();
            if (choix == 0) break;
            
            switch (choix) {
                case 1:
                    ajouterLivre();
                    break;
                case 2:
                    modifierLivre();
                    break;
                case 3:
                    supprimerLivre();
                    break;
                case 4:
                    LivreDAO.afficherTousLesLivres();
                    break;
                case 5:
                    LivreDAO.afficherTousLesLivres(); 
                    break;
                default:
                    System.out.println(" Choix invalide!");
            }
        }
    }
    
    private static void ajouterLivre() {
        System.out.println("\n--- AJOUTER UN LIVRE ---");
        System.out.print("Titre: ");
        String titre = lireStringNonVide();
        System.out.print("Auteur: ");
        String auteur = lireStringNonVide();
        System.out.print("Catégorie: ");
        String categorie = lireStringNonVide();
        System.out.print("Nombre d'exemplaires: ");
        int nombre = lireEntierPositif();
        
        Livre livre = new Livre(titre, auteur, categorie, nombre);
        LivreDAO.ajouter(livre);
    }
    
    private static void modifierLivre() {
        System.out.println("\n--- MODIFIER UN LIVRE ---");
        System.out.print("ID du livre à modifier: ");
        int id = lireEntier();
        
        Livre livre = LivreDAO.getLivreParId(id);
        if (livre == null) {
            System.out.println(" Livre non trouvé!");
            return;
        }
        
        System.out.println("Livre actuel: " + livre.getTitre());
        System.out.print("Nouveau titre (laisser vide pour conserver): ");
        String titre = scanner.nextLine();
        if (!titre.isEmpty()) livre.setTitre(titre);
        
        System.out.print("Nouvel auteur (laisser vide pour conserver): ");
        String auteur = scanner.nextLine();
        if (!auteur.isEmpty()) livre.setAuteur(auteur);
        
        System.out.print("Nouvelle catégorie (laisser vide pour conserver): ");
        String categorie = scanner.nextLine();
        if (!categorie.isEmpty()) livre.setCategorie(categorie);
        
        System.out.print("Nouveau nombre d'exemplaires (0 pour conserver): ");
        int nombre = lireEntier();
        if (nombre > 0) {
            int difference = nombre - livre.getNombreExemplaires();
            livre.setNombreExemplaires(nombre);
            livre.setDisponibles(livre.getDisponibles() + difference);
        }
        
        LivreDAO.modifier(livre);
    }
    
    private static void supprimerLivre() {
        System.out.println("\n--- SUPPRIMER UN LIVRE ---");
        System.out.print("ID du livre à supprimer: ");
        int id = lireEntier();
        
        System.out.print("Êtes-vous sûr? (O/N): ");
        String confirmation = scanner.nextLine();
        if (confirmation.equalsIgnoreCase("O")) {
            LivreDAO.supprimer(id);
        } else {
            System.out.println("Suppression annulée.");
        }
    }
    
    private static void menuGestionMembres() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║               GESTION DES MEMBRES                        ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Inscrire un nouveau membre                             ║");
            System.out.println("║  2. Modifier un membre                                     ║");
            System.out.println("║  3. Désactiver un membre                                  ║");
            System.out.println("║  4. Afficher tous les membres                             ║");
            System.out.println("║  5. Rechercher un membre                                  ║");
            System.out.println("║  0. Retour au menu principal                               ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
            System.out.print("Votre choix: ");
            
            int choix = lireEntier();
            if (choix == 0) break;
            
            switch (choix) {
                case 1:
                    ajouterMembre();
                    break;
                case 2:
                    modifierMembre();
                    break;
                case 3:
                    supprimerMembre();
                    break;
                case 4:
                    MembreDAO.afficherTousLesMembres();
                    break;
                case 5:
                    rechercherMembre();
                    break;
                default:
                    System.out.println(" Choix invalide!");
            }
        }
    }
    
    private static void ajouterMembre() {
        System.out.println("\n--- INSCRIPTION D'UN NOUVEAU MEMBRE ---");
        System.out.print("Nom: ");
        String nom = lireStringNonVide();
        System.out.print("Prénom: ");
        String prenom = lireStringNonVide();
        System.out.print("Email: ");
        String email = lireEmail();
        
        Membre membre = new Membre(nom, prenom, email);
        MembreDAO.inscription(membre);
    }
    
    private static void modifierMembre() {
        System.out.println("\n--- MODIFIER UN MEMBRE ---");
        System.out.print("ID du membre à modifier: ");
        int id = lireEntier();
        
        Membre membre = MembreDAO.getMembreParId(id);
        if (membre == null) {
            System.out.println("Membre non trouvé!");
            return;
        }
        
        System.out.println("Membre actuel: " + membre.getFullName());
        System.out.print("Nouveau nom (laisser vide pour conserver): ");
        String nom = scanner.nextLine();
        if (!nom.isEmpty()) membre.setNom(nom);
        
        System.out.print("Nouveau prénom (laisser vide pour conserver): ");
        String prenom = scanner.nextLine();
        if (!prenom.isEmpty()) membre.setPrenom(prenom);
        
        System.out.print("Nouvel email (laisser vide pour conserver): ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) membre.setEmail(email);
        
        MembreDAO.modifier(membre);
    }
    


    private static void supprimerMembre() {
        System.out.println("\n--- DÉSACTIVER UN MEMBRE ---");
        System.out.print("ID du membre à désactiver: ");
        int id = lireEntier();
        
        System.out.print("Êtes-vous sûr? (O/N): ");
        String confirmation = scanner.nextLine();
        if (confirmation.equalsIgnoreCase("O")) {
            MembreDAO.supprimer(id);
        } else {
            System.out.println("Opération annulée.");
        }
    }
    
    private static void rechercherMembre() {
        System.out.println("\n--- RECHERCHER UN MEMBRE ---");
        System.out.print("Nom à rechercher: ");
        String nom = lireStringNonVide();
        
        List<Membre> membres = MembreDAO.rechercherParNom(nom);
        if (membres.isEmpty()) {
            System.out.println(" Aucun membre trouvé avec ce nom.");
        } else {
            Membre.afficherMembres(membres);
        }
    }
    
    private static void menuGestionEmprunts() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║               GESTION DES EMPRUNTS                        ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Enregistrer un emprunt                                 ║");
            System.out.println("║  2. Traiter un retour                                      ║");
            System.out.println("║  3. Afficher tous les emprunts                            ║");
            System.out.println("║  4. Afficher les emprunts en cours                         ║");
            System.out.println("║  5. Historique d'un membre                                ║");
            System.out.println("║  0. Retour au menu principal                               ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
            System.out.print("Votre choix: ");
            
            int choix = lireEntier();
            if (choix == 0) break;
            
            switch (choix) {
                case 1:
                    enregistrerEmprunt();
                    break;
                case 2:
                    traiterRetour();
                    break;
                case 3:
                    EmpruntDAO.afficherTousLesEmprunts();
                    break;
                case 4:
                    EmpruntDAO.afficherEmpruntsActifs();
                    break;
                case 5:
                    historiqueMembre();
                    break;
                default:
                    System.out.println(" Choix invalide!");
            }
        }
    }
    
    private static void enregistrerEmprunt() {
        System.out.println("\n--- ENREGISTRER UN EMPRUNT ---");
        
        System.out.print("ID du membre: ");
        int membreId = lireEntier();
        Membre membre = MembreDAO.getMembreParId(membreId);
        if (membre == null) {
            System.out.println(" Membre non trouvé!");
            return;
        }
        if (!membre.isActif()) {
            System.out.println(" Ce membre est inactif!");
            return;
        }
        
        System.out.print("ID du livre: ");
        int livreId = lireEntier();
        Livre livre = LivreDAO.getLivreParId(livreId);
        if (livre == null) {
            System.out.println(" Livre non trouvé!");
            return;
        }
        if (!livre.isDisponible()) {
            System.out.println(" Ce livre n'est pas disponible!");
            return;
        }
        
        
        int empruntsActifs = EmpruntDAO.getNombreEmpruntsActifsParMembre(membreId);
        if (empruntsActifs >= 3) {
            System.out.println(" Ce membre a déjà 3 emprunts en cours!");
            return;
        }
        
        
        Emprunt emprunt = new Emprunt(membreId, livreId);
        EmpruntDAO.enregistrerEmprunt(emprunt);
        
        
        LivreDAO.decrementerExemplaires(livreId);
        
        System.out.println("✓ Emprunt enregistré avec succès!");
        System.out.println("Date de retour prévue: " + emprunt.getDateRetourPrevue());
    }
    



    private static void traiterRetour() {
        System.out.println("\n--- TRAITER UN RETOUR ---");
        System.out.print("ID de l'emprunt: ");
        int empruntId = lireEntier();
        
        Emprunt emprunt = EmpruntDAO.getEmpruntParId(empruntId);
        if (emprunt == null) {
            System.out.println(" Emprunt non trouvé!");
            return;
        }
        if (emprunt.getStatut().equals("RETOURNE")) {
            System.out.println(" Ce livre a déjà été retourné!");
            return;
        }
        
        
        EmpruntDAO.traiterRetour(empruntId);
        
        LivreDAO.incrementerExemplaires(emprunt.getLivreId());
    }
    

    private static void historiqueMembre() {
        System.out.println("\n--- HISTORIQUE D'UN MEMBRE ---");
        System.out.print("ID du membre: ");
        int membreId = lireEntier();
        
        List<Emprunt> emprunts = EmpruntDAO.getEmpruntsParMembre(membreId);
        if (emprunts.isEmpty()) {
            System.out.println("Aucun emprunt trouvé pour ce membre.");
        } else {
            System.out.println("\n=== EMPRUNTS DU MEMBRE #" + membreId + " ===");
            for (Emprunt emp : emprunts) {
                emp.afficherDetails();
            }
            
            double totalPenalites = EmpruntDAO.getTotalPenalitesParMembre(membreId);
            System.out.println("Total des pénalités: " + totalPenalites + " CFA");
        }
    }
    
    private static void menuRechercheLivres() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║               RECHERCHE DE LIVRES                        ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Rechercher par titre                                   ║");
            System.out.println("║  2. Rechercher par auteur                                  ║");
            System.out.println("║  3. Rechercher par catégorie                               ║");
            System.out.println("║  4. Afficher tous les livres                              ║");
            System.out.println("║  0. Retour au menu principal                               ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
            System.out.print("Votre choix: ");
            
            int choix = lireEntier();
            if (choix == 0) break;
            
            switch (choix) {
                case 1:
                    rechercherParTitre();
                    break;
                case 2:
                    rechercherParAuteur();
                    break;
                case 3:
                    rechercherParCategorie();
                    break;
                case 4:
                    LivreDAO.afficherTousLesLivres();
                    break;
                default:
                    System.out.println(" Choix invalide!");
            }
        }
    }
    
    private static void rechercherParTitre() {
        System.out.print("Titre à rechercher: ");
        String titre = lireStringNonVide();
        List<Livre> livres = LivreDAO.rechercherParTitre(titre);
        afficherResultatsLivres(livres);
    }
    
    private static void rechercherParAuteur() {
        System.out.print("Auteur à rechercher: ");
        String auteur = lireStringNonVide();
        List<Livre> livres = LivreDAO.rechercherParAuteur(auteur);
        afficherResultatsLivres(livres);
    }
    
    private static void rechercherParCategorie() {
        System.out.print("Catégorie à rechercher: ");
        String categorie = lireStringNonVide();
        List<Livre> livres = LivreDAO.rechercherParCategorie(categorie);
        afficherResultatsLivres(livres);
    }
    
    private static void afficherResultatsLivres(List<Livre> livres) {
        if (livres.isEmpty()) {
            System.out.println(" Aucun livre trouvé.");
        } else {
            System.out.println("\n=== RÉSULTATS DE RECHERCHE (" + livres.size() + " livre(s)) ===");
            for (Livre livre : livres) {
                System.out.println(livre.afficherDetails());
            }
        }
    }
    
    private static void menuRetardsEtPenalites() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║            GESTION DES RETARDS ET PÉNALITÉS              ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║  1. Afficher les emprunts en retard                        ║");
            System.out.println("║  2. Calculer pénalité pour un emprunt                      ║");
            System.out.println("║  3. Pénalités totales d'un membre                          ║");
            System.out.println("║  4. Enregistrer un retour avec pénalité                   ║");
            System.out.println("║  0. Retour au menu principal                               ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
            System.out.print("Votre choix: ");
            
            int choix = lireEntier();
            if (choix == 0) break;
            
            switch (choix) {
                case 1:
                    EmpruntDAO.afficherEmpruntsEnRetard();
                    break;
                case 2:
                    calculerPenaliteEmprunt();
                    break;
                case 3:
                    penalitesTotalesMembre();
                    break;
                case 4:
                    traiterRetour();
                    break;
                default:
                    System.out.println(" Choix invalide!");
            }
        }
    }
    
    private static void calculerPenaliteEmprunt() {
        System.out.print("ID de l'emprunt: ");
        int empruntId = lireEntier();
        double penalite = EmpruntDAO.calculerPenalite(empruntId);
        
        if (penalite > 0) {
            System.out.println(" Pénalité: " + penalite + " CFA");
        } else {
            System.out.println("✓ Aucune pénalité pour cet emprunt.");
        }
    }
    
    private static void penalitesTotalesMembre() {
        System.out.print("ID du membre: ");
        int membreId = lireEntier();
        double total = EmpruntDAO.getTotalPenalitesParMembre(membreId);
        System.out.println("Total des pénalités pour ce membre: " + total + " CFA");
    }
    
    
    private static void afficherStatistiques() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║               STATISTIQUES DE LA BIBLIOTHÈQUE            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
        List<Livre> tousLivres = LivreDAO.getTousLesLivres();
        List<Livre> livresDisponibles = LivreDAO.getLivresDisponibles();
        List<Membre> membres = MembreDAO.afficherTousLesMembres();
        List<Emprunt> empruntsActifs = EmpruntDAO.getEmpruntsActifs();
        List<Emprunt> empruntsRetard = EmpruntDAO.getEmpruntsEnRetard();
        
        System.out.println("\n LIVRES:");
        System.out.println("   - Total des livres: " + tousLivres.size());
        System.out.println("   - Livres disponibles: " + livresDisponibles.size());
        int totalExemplaires = tousLivres.stream().mapToInt(Livre::getNombreExemplaires).sum();
        System.out.println("   - Total des exemplaires: " + totalExemplaires);
        
        System.out.println("\n MEMBRES:");
        System.out.println("   - Total des membres: " + membres.size());
        long membresActifs = membres.stream().filter(Membre::isActif).count();
        System.out.println("   - Membres actifs: " + membresActifs);
        
        System.out.println("\n EMPRUNTS:");
        System.out.println("   - Emprunts en cours: " + empruntsActifs.size());
        System.out.println("   - Emprunts en retard: " + empruntsRetard.size());
        
        if (!empruntsRetard.isEmpty()) {
            double totalPenalites = empruntsRetard.stream()
                .mapToDouble(e -> e.getJoursRetard() * 100)
                .sum();
            System.out.println("   - Pénalités potentielles: " + totalPenalites + " CFA");
        }
        
        System.out.println();
    }

    private static int lireEntier() {
        while (true) {
            try {
                String input = scanner.nextLine();
                if (input.isEmpty()) return 0;
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.print("Entier invalide. Réessayez: ");
            }
        }
    }
    
    private static int lireEntierPositif() {
        while (true) {
            int valeur = lireEntier();
            if (valeur > 0) {
                return valeur;
            }
            System.out.print(" Valeur positive requise. Réessayez: ");
        }
    }
    
    private static String lireStringNonVide() {
        while (true) {
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.print(" Ce champ ne peut pas être vide. Réessayez: ");
        }
    }
    
    private static String lireEmail() {
        while (true) {
            String email = scanner.nextLine().trim();
            if (email.isEmpty()) {
                System.out.print(" Email requis. Réessayez: ");
                continue;
            }
            if (isValidEmail(email)) {
                return email;
            }
            System.out.print(" Format d'email invalide. Réessayez: ");
        }
    }
    
    private static boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return Pattern.matches(emailRegex, email);
    }
}

