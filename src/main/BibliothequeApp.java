package main;

import dao.DBConnection;
import utils.Menu;
import java.sql.Connection;

public class BibliothequeApp {
    
    public static void main(String[] args) {
        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                  ║");
        System.out.println("║         SYSTÈME DE GESTION DE BIBLIOTHÈQUE                ║");
        System.out.println("║                                                                  ║");
        System.out.println("║            Application Java avec Base de Données                ║");
        System.out.println("║            PostgreSQL - JDBC - POO                              ║");
        System.out.println("║                                                                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝");
        
        
        DBConnection.afficherInfoConnexion();
        if (!testerConnexion()) {
            System.err.println("\n ATTENTION: Impossible de se connecter à la base de données!");
            System.err.println("Veuillez vérifier:");
            System.err.println("1. PostgreSQL est installé et en cours d'exécution");
            System.err.println("2. La base de données 'bibliotheque' existe");
            System.err.println("3. Le fichier schema.sql a été exécuté");
            System.err.println("4. Les paramètres de connexion dans DBConnection.java sont corrects");
            
            System.out.print("\nVoulez-vous continuer quand même? (Les opérations base de données échoueront) (O/N): ");
            java.util.Scanner tempScanner = new java.util.Scanner(System.in);
            String reponse = tempScanner.nextLine();
            if (!reponse.equalsIgnoreCase("O")) {
                System.out.println("Application fermée. Veuillez d'abord configurer la base de données.");
                return;
            }
        }
        
        System.out.println("═══════════════════════════════════════════════════════════════════");
        System.out.println("                       BIENVENUE!");
        System.out.println("═══════════════════════════════════════════════════════════════════");
        System.out.println("\nCe système vous permet de:");
        System.out.println("   Gérer le catalogue de livres");
        System.out.println("   Enregistrer et gérer les membres");
        System.out.println("   Suivre les emprunts et retours");
        System.out.println("   Rechercher des livres");
        System.out.println("   Gérer les retards et pénalités");
        System.out.println("\nPénalité pour retard: 100 CFA par jour");
        System.out.println("Durée d'emprunt: 14 jours");
        System.out.println("───────────────────────────────────────────────────────────────────");
        
        try {
            Menu.afficherMenuPrincipal();
        } catch (Exception e) {
            System.err.println("\n✗ Une erreur inattendue s'est produite:");
            e.printStackTrace();
            System.err.println("\nL'application va fermer.");
        } finally {
            DBConnection.closeConnection();
        }
    }
    
    private static boolean testerConnexion() {
        try {
            Connection conn = DBConnection.getConnection();
            return conn != null && !conn.isClosed();
        } catch (Exception e) {
            return false;
        }
    }
}

