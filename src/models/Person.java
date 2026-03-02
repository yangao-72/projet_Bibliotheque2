package models;

public abstract class Person {
    private int id;
    private String nom;
    private String prenom;
    
    public Person() {
        this.id = 0;
        this.nom = "";
        this.prenom = "";
    }
    
    public Person(int id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public abstract String afficherDetails();
    
    public String getFullName() {
        return this.nom + " " + this.prenom;
    }
    
    @Override
    public String toString() {
        return "Person{id=" + id + ", nom='" + nom + "', prenom='" + prenom + "'}";
    }
}

