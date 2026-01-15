/**
 * Contient les classes de données (POJO) représentant les entités du jeu.
 * <p>
 * Inclut les Jeux, les Utilisateurs, les Achats et les éléments de bibliothèque.
 * </p>
 */
package fr.esiea.gamestore.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;

/**
 * Représente un jeu nécessitant un abonnement récurrent (MMORPG, etc.).
 * <p>
 * En plus du prix d'achat (souvent nul ou faible), il possède un coût mensuel.
 * </p>
 */
public class JeuAbonnement extends Jeu implements IEnLigne {
    private double fraisMensuels;
    private String periodicite;

    public JeuAbonnement() {
        super();
    }

    public JeuAbonnement(String titre, String studio, String genre, LocalDate dateSortie, double prix, double fraisMensuels) {
        super(titre, studio, genre, dateSortie, prix);
        this.fraisMensuels = fraisMensuels;
        this.periodicite = "Mensuel";
    }

    @Override
    public void afficherDetails() {
        System.out.println("[ABO] " + getTitre() + " - Coût: " + fraisMensuels + "€/mois");
    }

    @Override
    public boolean connecterServeur() { return true; }

    @Override
    @JsonIgnore
    public int getPingMoyen() { return 15; }

    public double getFraisMensuels() { return fraisMensuels; }
    public void setFraisMensuels(double fraisMensuels) { this.fraisMensuels = fraisMensuels; }
    public String getPeriodicite() { return periodicite; }
    public void setPeriodicite(String periodicite) { this.periodicite = periodicite; }

}