package dao;

import models.Livre;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Class LivreDAO - Data Access Object for Livre (Book) entity
 * Handles all database operations for books
 * 
 * Operations:
 * - Create (ajouter)
 * - Read (rechercher, afficher)
 * - Update (modifier)
 * - Delete (supprimer)
 */
public class LivreDAO {
    
    /**
     * Add a new book to the database
     * @param livre The book object to add
     * @return The added book with its generated ID, or null if failed
     */
    public static Livre ajouter(Livre livre) {
        String sql = "INSERT INTO livres (titre, auteur, categorie, nombre_exemplaires, disponibles) " +
                     "VALUES (?, ?, ?, ?, ?) RETURNING id";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, livre.getTitre());
            stmt.setString(2, livre.getAuteur());
            stmt.setString(3, livre.getCategorie());
            stmt.setInt(4, livre.getNombreExemplaires());
            stmt.setInt(5, livre.getDisponibles());
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                livre.setId(rs.getInt("id"));
                System.out.println("✓ Livre ajouté avec succès: " + livre.getTitre());
                return livre;
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de l'ajout du livre: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Get all books from the database
     * @return List of all books
     */
    public static List<Livre> getTousLesLivres() {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT * FROM livres ORDER BY id";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                livres.add(mapResultSetToLivre(rs));
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la récupération des livres: " + e.getMessage());
            e.printStackTrace();
        }
        return livres;
    }
    
    /**
     * Get a book by its ID
     * @param id The book ID
     * @return The book object or null if not found
     */
    public static Livre getLivreParId(int id) {
        String sql = "SELECT * FROM livres WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToLivre(rs);
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la recherche du livre: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Search books by title
     * @param titre The title to search for
     * @return List of matching books
     */
    public static List<Livre> rechercherParTitre(String titre) {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT * FROM livres WHERE LOWER(titre) LIKE LOWER(?) ORDER BY titre";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + titre + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                livres.add(mapResultSetToLivre(rs));
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la recherche par titre: " + e.getMessage());
            e.printStackTrace();
        }
        return livres;
    }
    
    /**
     * Search books by author
     * @param auteur The author to search for
     * @return List of matching books
     */
    public static List<Livre> rechercherParAuteur(String auteur) {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT * FROM livres WHERE LOWER(auteur) LIKE LOWER(?) ORDER BY auteur";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + auteur + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                livres.add(mapResultSetToLivre(rs));
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la recherche par auteur: " + e.getMessage());
            e.printStackTrace();
        }
        return livres;
    }
    
    /**
     * Search books by category
     * @param categorie The category to search for
     * @return List of matching books
     */
    public static List<Livre> rechercherParCategorie(String categorie) {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT * FROM livres WHERE LOWER(categorie) LIKE LOWER(?) ORDER BY categorie, titre";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + categorie + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                livres.add(mapResultSetToLivre(rs));
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la recherche par catégorie: " + e.getMessage());
            e.printStackTrace();
        }
        return livres;
    }
    
    /**
     * Get all available books
     * @return List of available books
     */
    public static List<Livre> getLivresDisponibles() {
        List<Livre> livres = new ArrayList<>();
        String sql = "SELECT * FROM livres WHERE disponibles > 0 ORDER BY titre";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                livres.add(mapResultSetToLivre(rs));
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la récupération des livres disponibles: " + e.getMessage());
            e.printStackTrace();
        }
        return livres;
    }
    
    /**
     * Update a book's information
     * @param livre The book object with updated information
     * @return true if update successful, false otherwise
     */
    public static boolean modifier(Livre livre) {
        String sql = "UPDATE livres SET titre = ?, auteur = ?, categorie = ?, " +
                     "nombre_exemplaires = ?, disponibles = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, livre.getTitre());
            stmt.setString(2, livre.getAuteur());
            stmt.setString(3, livre.getCategorie());
            stmt.setInt(4, livre.getNombreExemplaires());
            stmt.setInt(5, livre.getDisponibles());
            stmt.setInt(6, livre.getId());
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✓ Livre modifié avec succès: " + livre.getTitre());
                return true;
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la modification du livre: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Delete a book from the database
     * @param id The book ID to delete
     * @return true if deletion successful, false otherwise
     */
    public static boolean supprimer(int id) {
        String sql = "DELETE FROM livres WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("✓ Livre supprimé avec succès (ID: " + id + ")");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la suppression du livre: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Decrement available copies when a book is borrowed
     * @param id The book ID
     * @return true if successful, false otherwise
     */
    public static boolean decrementerExemplaires(int id) {
        String sql = "UPDATE livres SET disponibles = disponibles - 1 WHERE id = ? AND disponibles > 0";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la décrémentation des exemplaires: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Increment available copies when a book is returned
     * @param id The book ID
     * @return true if successful, false otherwise
     */
    public static boolean incrementerExemplaires(int id) {
        String sql = "UPDATE livres SET disponibles = disponibles + 1 WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de l'incrémentation des exemplaires: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Helper method to map ResultSet to Livre object
     * @param rs The ResultSet from database query
     * @return A Livre object
     * @throws SQLException if mapping fails
     */
    private static Livre mapResultSetToLivre(ResultSet rs) throws SQLException {
        return new Livre(
            rs.getInt("id"),
            rs.getString("titre"),
            rs.getString("auteur"),
            rs.getString("categorie"),
            rs.getInt("nombre_exemplaires"),
            rs.getInt("disponibles")
        );
    }
    
    /**
     * Display all books in a formatted table
     */
    public static void afficherTousLesLivres() {
        List<Livre> livres = getTousLesLivres();
        System.out.println("\n=== CATALOGUE COMPLET DES LIVRES ===");
        System.out.println(String.format("%-5s %-40s %-25s %-20s %-10s %-10s", 
                "ID", "Titre", "Auteur", "Catégorie", "Total", "Dispo"));
        System.out.println("-".repeat(115));
        
        for (Livre livre : livres) {
            System.out.println(String.format("%-5d %-40s %-25s %-20s %-10d %-10d",
                    livre.getId(), 
                    truncate(livre.getTitre(), 40), 
                    truncate(livre.getAuteur(), 25), 
                    truncate(livre.getCategorie(), 20),
                    livre.getNombreExemplaires(),
                    livre.getDisponibles()));
        }
        System.out.println("Total: " + livres.size() + " livre(s)\n");
    }
    
    /**
     * Helper method to truncate strings
     */
    private static String truncate(String str, int maxLength) {
        if (str == null) return "";
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
}

