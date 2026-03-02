package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/bibliotheque";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";    
    
    
    private static Connection connection = null;
    
    private DBConnection() {

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }
    
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println(" Connexion à la base de données établie avec succès!");
            } catch (SQLException e) {
                System.err.println(" Échec de connexion à la base de données!");
                System.err.println("Erreur: " + e.getMessage());
                throw e;
            }
        }
        return connection;
    }
    
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println(" Connexion à la base de données fermée!");
            } catch (SQLException e) {
                System.err.println(" Erreur lors de la fermeture de la connexion!");
                e.printStackTrace();
            }
        }
    }
    
    public static boolean testerConnexion() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println(" Test de connexion échoué: " + e.getMessage());
            return false;
        }
    }
    
    public static void afficherInfoConnexion() {
        System.out.println("\n=== INFORMATIONS DE CONNEXION ===");
        System.out.println("URL: " + URL);
        System.out.println("User: " + USER);
        System.out.println("Base de données: bibliotheque");
        System.out.println("Statut: " + (testerConnexion() ? "CONNECTÉ" : "DÉCONNECTÉ"));
        System.out.println("===================================\n");
    }
}

