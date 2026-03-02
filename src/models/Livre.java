package models;

import java.util.ArrayList;
import java.util.List;

public class Livre extends Person {
    
    
    private String titre;
    private String auteur;
    private String categorie;
    private int nombreExemplaires;
    private int disponibles;
    
    public Livre() {
        super();
        this.titre = "";
        this.auteur = "";
        this.categorie = "";
        this.nombreExemplaires = 0;
        this.disponibles = 0;
    }

    public Livre(int id, String titre, String auteur, String categorie, 
                 int nombreExemplaires, int disponibles) {
        super(id, "", ""); 
        this.titre = titre;
        this.auteur = auteur;
        this.categorie = categorie;
        this.nombreExemplaires = nombreExemplaires;
        this.disponibles = disponibles;
    }
    
    public Livre(String titre, String auteur, String categorie, int nombreExemplaires) {
        super(0, "", "");
        this.titre = titre;
        this.auteur = auteur;
        this.categorie = categorie;
        this.nombreExemplaires = nombreExemplaires;
        this.disponibles = nombreExemplaires;
    }
    

    public String getTitre() {
        return titre;
    }
    
    public void setTitre(String titre) {
        this.titre = titre;
    }
    
    public String getAuteur() {
        return auteur;
    }
    
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }
    
    public String getCategorie() {
        return categorie;
    }
    
    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }
    
    public int getNombreExemplaires() {
        return nombreExemplaires;
    }
    
    public void setNombreExemplaires(int nombreExemplaires) {
        this.nombreExemplaires = nombreExemplaires;
    }
    
    public int getDisponibles() {
        return disponibles;
    }
    
    public void setDisponibles(int disponibles) {
        this.disponibles = disponibles;
    }
    
    public boolean isDisponible() {
        return this.disponibles > 0;
    }
    
    public boolean emprunter() {
        if (this.disponibles > 0) {
            this.disponibles--;
            return true;
        }
        return false;
    }
    
    public void retourner() {
        if (this.disponibles < this.nombreExemplaires) {
            this.disponibles++;
        }
    }
    
    public static List<Livre> rechercherLivres(List<Livre> livres, String critere, String valeur) {
        List<Livre> resultats = new ArrayList<>();
        String valeurLower = valeur.toLowerCase();
        
        for (Livre livre : livres) {
            if ("titre".equalsIgnoreCase(critere)) {
                if (livre.getTitre().toLowerCase().contains(valeurLower)) {
                    resultats.add(livre);
                }
            } else if ("categorie".equalsIgnoreCase(critere)) {
                if (livre.getCategorie().toLowerCase().contains(valeurLower)) {
                    resultats.add(livre);
                }
            } else if ("auteur".equalsIgnoreCase(critere)) {
                if (livre.getAuteur().toLowerCase().contains(valeurLower)) {
                    resultats.add(livre);
                }
            }
        }
        return resultats;
    }
    
    public static void afficherLivresDisponibles(List<Livre> livres) {
        System.out.println("\n=== LIVRES DISPONIBLES ===");
        System.out.println(String.format("%-5s %-40s %-25s %-20s %-10s %-10s", 
                "ID", "Titre", "Auteur", "Catégorie", "Total", "Dispo"));
        System.out.println("-".repeat(115));
        
        for (Livre livre : livres) {
            if (livre.isDisponible()) {
                System.out.println(String.format("%-5d %-40s %-25s %-20s %-10d %-10d",
                        livre.getId(), 
                        truncate(livre.getTitre(), 40), 
                        truncate(livre.getAuteur(), 25), 
                        truncate(livre.getCategorie(), 20),
                        livre.getNombreExemplaires(),
                        livre.getDisponibles()));
            }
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
        return String.format("LIVRE #%d\n" +
                "══════════════════════════════════════\n" +
                "Titre: %s\n" +
                "Auteur: %s\n" +
                "Catégorie: %s\n" +
                "Exemplaires: %d/%d\n" +
                "Statut: %s\n" +
                "══════════════════════════════════════",
                getId(), titre, auteur, categorie, 
                disponibles, nombreExemplaires,
                isDisponible() ? "DISPONIBLE" : "EMPRUNTÉ");
    }
    
    @Override
    public String toString() {
        return String.format("Livre{id=%d, titre='%s', auteur='%s', categorie='%s', disponibles=%d/%d}",
                getId(), titre, auteur, categorie, disponibles, nombreExemplaires);
    }
}

