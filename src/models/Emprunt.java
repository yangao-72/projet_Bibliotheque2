package models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprunt {
    private int idEmprunt;
    private int membreId;
    private int livreId;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;
    private BigDecimal penalite;
    private String statut;
    
   
    private static final BigDecimal PENALITE_PAR_JOUR = new BigDecimal("100"); 
    private static final int JOURS_EMPRUNT = 14; 
    
    public Emprunt() {
        this.idEmprunt = 0;
        this.membreId = 0;
        this.livreId = 0;
        this.dateEmprunt = LocalDate.now();
        this.dateRetourPrevue = LocalDate.now().plusDays(JOURS_EMPRUNT);
        this.dateRetourEffective = null;
        this.penalite = BigDecimal.ZERO;
        this.statut = "ACTIF";
    }
    
    public Emprunt(int idEmprunt, int membreId, int livreId, LocalDate dateEmprunt,
                   LocalDate dateRetourPrevue, LocalDate dateRetourEffective, 
                   BigDecimal penalite, String statut) {
        this.idEmprunt = idEmprunt;
        this.membreId = membreId;
        this.livreId = livreId;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
        this.dateRetourEffective = dateRetourEffective;
        this.penalite = penalite;
        this.statut = statut;
    }
    
    public Emprunt(int membreId, int livreId) {
        this();
        this.membreId = membreId;
        this.livreId = livreId;
    }
    
    public int getIdEmprunt() {
        return idEmprunt;
    }
    
    public void setIdEmprunt(int idEmprunt) {
        this.idEmprunt = idEmprunt;
    }
    
    public int getMembreId() {
        return membreId;
    }
    
    public void setMembreId(int membreId) {
        this.membreId = membreId;
    }
    
    public int getLivreId() {
        return livreId;
    }
    
    public void setLivreId(int livreId) {
        this.livreId = livreId;
    }
    
    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }
    
    public void setDateEmprunt(LocalDate dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }
    
    public LocalDate getDateRetourPrevue() {
        return dateRetourPrevue;
    }
    
    public void setDateRetourPrevue(LocalDate dateRetourPrevue) {
        this.dateRetourPrevue = dateRetourPrevue;
    }
    
    public LocalDate getDateRetourEffective() {
        return dateRetourEffective;
    }
    
    public void setDateRetourEffective(LocalDate dateRetourEffective) {
        this.dateRetourEffective = dateRetourEffective;
    }
    
    public BigDecimal getPenalite() {
        return penalite;
    }
    
    public void setPenalite(BigDecimal penalite) {
        this.penalite = penalite;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    public long getJoursRetard() {
        LocalDate dateReference = (this.dateRetourEffective != null) 
            ? this.dateRetourEffective 
            : LocalDate.now();
        return ChronoUnit.DAYS.between(this.dateRetourPrevue, dateReference);
    }
    
    public BigDecimal calculerPenalite() {
        long joursRetard = getJoursRetard();
        if (joursRetard > 0) {
            this.penalite = PENALITE_PAR_JOUR.multiply(new BigDecimal(joursRetard))
                                              .setScale(2, RoundingMode.HALF_UP);
            this.statut = "RETARD";
        } else {
            this.penalite = BigDecimal.ZERO;
            if (this.dateRetourEffective != null) {
                this.statut = "RETOURNE";
            } else {
                this.statut = "ACTIF";
            }
        }
        return this.penalite;
    }
    
    public BigDecimal retournerLivre() {
        this.dateRetourEffective = LocalDate.now();
        return calculerPenalite();
    }
    
    public boolean isEnRetard() {
        if (this.dateRetourEffective != null) {
            return this.dateRetourEffective.isAfter(this.dateRetourPrevue);
        }
        return LocalDate.now().isAfter(this.dateRetourPrevue);
    }
    
    public void afficherDetails() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("          DÉTAILS DE L'EMPRUNT            ");
        System.out.println("═══════════════════════════════════════════");
        System.out.println("ID Emprunt: " + idEmprunt);
        System.out.println("ID Membre: " + membreId);
        System.out.println("ID Livre: " + livreId);
        System.out.println("Date d'emprunt: " + dateEmprunt);
        System.out.println("Date retour prévue: " + dateRetourPrevue);
        System.out.println("Date retour effective: " + 
                          (dateRetourEffective != null ? dateRetourEffective : "En cours"));
        System.out.println("Jours de retard: " + (isEnRetard() ? getJoursRetard() : 0));
        System.out.println("Pénalité: " + penalite + " CFA");
        System.out.println("Statut: " + statut);
        System.out.println("═══════════════════════════════════════════");
    }
    
    @Override
    public String toString() {
        return String.format("Emprunt{id=%d, membre=%d, livre=%d, date=%s, retour=%s, pénalité=%s, statut=%s}",
                idEmprunt, membreId, livreId, dateEmprunt, 
                dateRetourPrevue, penalite, statut);
    }
}

