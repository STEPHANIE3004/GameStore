package fr.esiea.gamestore.model;

import java.time.LocalDate;

public class JeuAbonnement extends Jeu implements IEnLigne {
    private double fraisMensuels;
    private String periodicite;

    public JeuAbonnement(String titre, String studio, String genre, LocalDate dateSortie, double prix, double fraisMensuels) {
        super(titre, studio, genre, dateSortie, prix);
        this.fraisMensuels = fraisMensuels; // Utilise bien ce nom, pas "fraisAbonnement"
        this.periodicite = "Mensuel";
    }

    @Override
    public void afficherDetails() {
        System.out.println("[ABO] " + getTitre() + " - Coût: " + fraisMensuels + "€/mois");
    }

    @Override
    public boolean connecterServeur() { return true; }

    @Override
    public int getPingMoyen() { return 15; }
}