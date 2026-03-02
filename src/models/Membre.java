package models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Membre extends Person {
    private String email;
    private LocalDate adhesionDate;
    private boolean actif;
    
    public Membre() {
        super();
        this.email = "";
        this.adhesionDate = LocalDate.now();
        this.actif = true;
    }
    
    public Membre(int id, String nom, String prenom, String email, LocalDate adhesionDate) {
        super(id, nom, prenom);
        this.email = email;
        this.adhesionDate = adhesionDate;
        this.actif = true;
    }

    public Membre(String nom, String prenom, String email) {
        super(0, nom, prenom);
        this.email = email;
        this.adhesionDate = LocalDate.now();
        this.actif = true;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDate getAdhesionDate() {
        return adhesionDate;
    }
    
    public void setAdhesionDate(LocalDate adhesionDate) {
        this.adhesionDate = adhesionDate;
    }
    
    public boolean isActif() {
        return actif;
    }
    
    public void setActif(boolean actif) {
        this.actif = actif;
    }
    
    public long getDureeAdhesionJours() {
        return java.time.temporal.ChronoUnit.DAYS.between(this.adhesionDate, LocalDate.now());
    }
    
    public static List<Membre> rechercherMembres(List<Membre> membres, String nom) {
        List<Membre> resultats = new ArrayList<>();
        String nomLower = nom.toLowerCase();
        
        for (Membre membre : membres) {
            if (membre.getNom().toLowerCase().contains(nomLower) || 
                membre.getPrenom().toLowerCase().contains(nomLower) ||
                membre.getFullName().toLowerCase().contains(nomLower)) {
                resultats.add(membre);
            }
        }
        return resultats;
    }

    public static void afficherMembres(List<Membre> membres) {
        System.out.println("\n=== LISTE DES MEMBRES ===");
        System.out.println(String.format("%-5s %-20s %-20s %-30s %-15s %-10s", 
                "ID", "Nom", "Prénom", "Email", "Adhésion", "Statut"));
        System.out.println("-".repeat(100));
        
        for (Membre membre : membres) {
            System.out.println(String.format("%-5d %-20s %-20s %-30s %-15s %-10s",
                    membre.getId(),
                    truncate(membre.getNom(), 20),
                    truncate(membre.getPrenom(), 20),
                    truncate(membre.getEmail(), 30),
                    membre.getAdhesionDate().toString(),
                    membre.isActif() ? "ACTIF" : "INACTIF"));
        }
    }
    
    private static String truncate(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
    
    @Override
    public String afficherDetails() {
        return String.format("MEMBRE #%d\n" +
                "══════════════════════════════════════\n" +
                "Nom: %s %s\n" +
                "Email: %s\n" +
                "Date d'adhésion: %s\n" +
                "Durée d'adhésion: %d jours\n" +
                "Statut: %s\n" +
                "══════════════════════════════════════",
                getId(), getNom(), getPrenom(), email, 
                adhesionDate, getDureeAdhesionJours(),
                actif ? "ACTIF" : "INACTIF");
    }
    
    @Override
    public String toString() {
        return String.format("Membre{id=%d, nom='%s', prenom='%s', email='%s', adhesion=%s}",
                getId(), getNom(), getPrenom(), email, adhesionDate);
    }
}

