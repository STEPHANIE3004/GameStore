package fr.esiea.gamestore.model;

import java.time.LocalDate;

public class JeuMulti extends Jeu implements IEnLigne {
    private int maxJoueurs;
    private boolean modeCoop;

    public JeuMulti(String titre, String studio, String genre, LocalDate dateSortie, double prix, int maxJoueurs, boolean coop) {
        super(titre, studio, genre, dateSortie, prix);
        this.maxJoueurs = maxJoueurs;
        this.modeCoop = coop;
    }

    @Override
    public void afficherDetails() {
        System.out.println("[MULTI] " + getTitre() + " - Joueurs max: " + maxJoueurs);
    }

    @Override
    public boolean connecterServeur() { return true; }

    @Override
    public int getPingMoyen() { return 25; }
}