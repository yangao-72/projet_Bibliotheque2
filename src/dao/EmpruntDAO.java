package dao;

import models.Emprunt;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmpruntDAO {
    
   
    private static final double PENALITE_PAR_JOUR = 100.0;
    
    public static Emprunt enregistrerEmprunt(Emprunt emprunt) {
        String sql = "INSERT INTO emprunts (membre_id, livre_id, date_emprunt, " +
                     "date_retour_prevue, statut, penalite) VALUES (?, ?, ?, ?, ?, ?) RETURNING id";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, emprunt.getMembreId());
            stmt.setInt(2, emprunt.getLivreId());
            stmt.setDate(3, Date.valueOf(emprunt.getDateEmprunt()));
            stmt.setDate(4, Date.valueOf(emprunt.getDateRetourPrevue()));
            stmt.setString(5, emprunt.getStatut());
            stmt.setDouble(6, emprunt.getPenalite().doubleValue());
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                emprunt.setIdEmprunt(rs.getInt("id"));
                System.out.println("Emprunt enregistré avec succès!");
                return emprunt;
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'enregistrement de l'emprunt: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    public static List<Emprunt> getTousLesEmprunts() {
        List<Emprunt> emprunts = new ArrayList<>();
        String sql = "SELECT * FROM emprunts ORDER BY id";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                emprunts.add(mapResultSetToEmprunt(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des emprunts: " + e.getMessage());
            e.printStackTrace();
        }
        return emprunts;
    }
    
    public static Emprunt getEmpruntParId(int id) {
        String sql = "SELECT * FROM emprunts WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToEmprunt(rs);
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la recherche de l'emprunt: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    public static List<Emprunt> getEmpruntsActifs() {
        List<Emprunt> emprunts = new ArrayList<>();
        String sql = "SELECT * FROM emprunts WHERE statut = 'ACTIF' ORDER BY date_emprunt";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                emprunts.add(mapResultSetToEmprunt(rs));
            }
        } catch (SQLException e) {
            System.err.println(" Erreur lors de la récupération des emprunts actifs: " + e.getMessage());
            e.printStackTrace();
        }
        return emprunts;
    }
    
    public static List<Emprunt> getEmpruntsParMembre(int membreId) {
        List<Emprunt> emprunts = new ArrayList<>();
        String sql = "SELECT * FROM emprunts WHERE membre_id = ? ORDER BY date_emprunt DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, membreId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                emprunts.add(mapResultSetToEmprunt(rs));
            }
        } catch (SQLException e) {
            System.err.println(" Erreur lors de la récupération des emprunts du membre: " + e.getMessage());
            e.printStackTrace();
        }
        return emprunts;
    }
    
    public static List<Emprunt> getEmpruntsParLivre(int livreId) {
        List<Emprunt> emprunts = new ArrayList<>();
        String sql = "SELECT * FROM emprunts WHERE livre_id = ? ORDER BY date_emprunt DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, livreId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                emprunts.add(mapResultSetToEmprunt(rs));
            }
        } catch (SQLException e) {
            System.err.println(" Erreur lors de la récupération des emprunts du livre: " + e.getMessage());
            e.printStackTrace();
        }
        return emprunts;
    }
    
    public static List<Emprunt> getEmpruntsEnRetard() {
        List<Emprunt> emprunts = new ArrayList<>();
        String sql = "SELECT * FROM emprunts WHERE date_retour_prevue < CURRENT_DATE " +
                     "AND (statut = 'ACTIF' OR statut = 'RETARD') ORDER BY date_retour_prevue";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                emprunts.add(mapResultSetToEmprunt(rs));
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la récupération des emprunts en retard: " + e.getMessage());
            e.printStackTrace();
        }
        return emprunts;
    }
    
    public static Emprunt traiterRetour(int empruntId) {
        Emprunt emprunt = getEmpruntParId(empruntId);
        if (emprunt == null) {
            System.err.println("✗ Emprunt non trouvé!");
            return null;
        }
        
        LocalDate dateRetourEffective = LocalDate.now();
        long joursRetard = java.time.temporal.ChronoUnit.DAYS.between(
            emprunt.getDateRetourPrevue(), dateRetourEffective);
        
        double penalite = 0.0;
        String nouveauStatut;
        
        if (joursRetard > 0) {
            penalite = joursRetard * PENALITE_PAR_JOUR;
            nouveauStatut = "RETARD";
        } else {
            nouveauStatut = "RETOURNE";
        }
        
        String sql = "UPDATE emprunts SET date_retour_effective = ?, penalite = ?, " +
                     "statut = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDate(1, Date.valueOf(dateRetourEffective));
            stmt.setDouble(2, penalite);
            stmt.setString(3, nouveauStatut);
            stmt.setInt(4, empruntId);
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                emprunt.setDateRetourEffective(dateRetourEffective);
                emprunt.setPenalite(java.math.BigDecimal.valueOf(penalite));
                emprunt.setStatut(nouveauStatut);
                
                System.out.println("✓ Retour traité avec succès!");
                if (joursRetard > 0) {
                    System.out.println("⚠ PÉNALITÉ: " + penalite + " CFA (" + joursRetard + " jour(s) de retard)");
                } else {
                    System.out.println("✓ Retour à temps - Aucune pénalité");
                }
                
                return emprunt;
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors du traitement du retour: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    public static double calculerPenalite(int empruntId) {
        Emprunt emprunt = getEmpruntParId(empruntId);
        if (emprunt == null) {
            return 0.0;
        }
        
        LocalDate dateReference = (emprunt.getDateRetourEffective() != null) 
            ? emprunt.getDateRetourEffective() 
            : LocalDate.now();
        
        long joursRetard = java.time.temporal.ChronoUnit.DAYS.between(
            emprunt.getDateRetourPrevue(), dateReference);
        
        if (joursRetard > 0) {
            return joursRetard * PENALITE_PAR_JOUR;
        }
        return 0.0;
    }
    
    public static boolean modifierStatut(int empruntId, String statut) {
        String sql = "UPDATE emprunts SET statut = ? WHERE id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, statut);
            stmt.setInt(2, empruntId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la modification du statut: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    public static int getNombreEmpruntsActifsParMembre(int membreId) {
        String sql = "SELECT COUNT(*) FROM emprunts WHERE membre_id = ? AND statut = 'ACTIF'";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, membreId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors du comptage des emprunts actifs: " + e.getMessage());
            e.printStackTrace();
        }
        return 0;
    }
    
    public static double getTotalPenalitesParMembre(int membreId) {
        String sql = "SELECT SUM(penalite) FROM emprunts WHERE membre_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, membreId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors du calcul des pénalités: " + e.getMessage());
            e.printStackTrace();
        }
        return 0.0;
    }
    
    private static Emprunt mapResultSetToEmprunt(ResultSet rs) throws SQLException {
        Emprunt emprunt = new Emprunt(
            rs.getInt("id"),
            rs.getInt("membre_id"),
            rs.getInt("livre_id"),
            rs.getDate("date_emprunt").toLocalDate(),
            rs.getDate("date_retour_prevue").toLocalDate(),
            rs.getDate("date_retour_effective") != null 
                ? rs.getDate("date_retour_effective").toLocalDate() 
                : null,
            java.math.BigDecimal.valueOf(rs.getDouble("penalite")),
            rs.getString("statut")
        );
        return emprunt;
    }
    
    public static void afficherTousLesEmprunts() {
        List<Emprunt> emprunts = getTousLesEmprunts();
        System.out.println("\n=== HISTORIQUE DES EMPRUNTS ===");
        System.out.println(String.format("%-5s %-8s %-8s %-12s %-15s %-15s %-12s %-10s", 
                "ID", "Membre", "Livre", "Date Emp.", "Retour Prévue", 
                "Retour Eff.", "Pénalité", "Statut"));
        System.out.println("-".repeat(85));
        
        for (Emprunt emp : emprunts) {
            String retourEff = emp.getDateRetourEffective() != null 
                ? emp.getDateRetourEffective().toString() 
                : "En cours";
            String penalite = String.format("%.0f CFA", emp.getPenalite().doubleValue());
            
            System.out.println(String.format("%-5d %-8d %-8d %-12s %-15s %-15s %-12s %-10s",
                    emp.getIdEmprunt(),
                    emp.getMembreId(),
                    emp.getLivreId(),
                    emp.getDateEmprunt(),
                    emp.getDateRetourPrevue(),
                    retourEff,
                    penalite,
                    emp.getStatut()));
        }
        System.out.println("Total: " + emprunts.size() + " emprunt(s)\n");
    }
    



    public static void afficherEmpruntsActifs() {
        List<Emprunt> emprunts = getEmpruntsActifs();
        System.out.println("\n=== EMPRUNTS EN COURS ===");
        System.out.println(String.format("%-5s %-8s %-8s %-12s %-15s %-10s", 
                "ID", "Membre", "Livre", "Date Emp.", "Retour Prévue", "Statut"));
        System.out.println("-".repeat(65));
        
        for (Emprunt emp : emprunts) {
            System.out.println(String.format("%-5d %-8d %-8d %-12s %-15s %-10s",
                    emp.getIdEmprunt(),
                    emp.getMembreId(),
                    emp.getLivreId(),
                    emp.getDateEmprunt(),
                    emp.getDateRetourPrevue(),
                    emp.isEnRetard() ? "EN RETARD" : "À TEMPS"));
        }
        System.out.println("Total: " + emprunts.size() + " emprunt(s) en cours\n");
    }
    
    /**
     * Display overdue borrowings
     */
    public static void afficherEmpruntsEnRetard() {
        List<Emprunt> emprunts = getEmpruntsEnRetard();
        System.out.println("\n⚠ EMPRUNTS EN RETARD ⚠");
        System.out.println(String.format("%-5s %-8s %-8s %-12s %-15s %-12s", 
                "ID", "Membre", "Livre", "Date Emp.", "Retour Prévue", "Pénalité"));
        System.out.println("-".repeat(60));
        
        for (Emprunt emp : emprunts) {
            long joursRetard = emp.getJoursRetard();
            double penalite = joursRetard * PENALITE_PAR_JOUR;
            
            System.out.println(String.format("%-5d %-8d %-8d %-12s %-15s %-12.0f CFA",
                    emp.getIdEmprunt(),
                    emp.getMembreId(),
                    emp.getLivreId(),
                    emp.getDateEmprunt(),
                    emp.getDateRetourPrevue(),
                    penalite));
        }
        System.out.println("Total: " + emprunts.size() + " emprunt(s) en retard\n");
    }
}

