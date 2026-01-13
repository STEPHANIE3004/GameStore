package fr.esiea.gamestore.model;

import java.time.LocalDate;

public class JeuMultijoueur {
    private int nbMaxJoueurs;
    private boolean modeCoop;

    public JeuMultijoueur(String titre, String studioDeveloppement, String genre, LocalDate dateSortie, double prix, int nbMaxJoueurs, boolean modeCoop) {
        super(titre, studio, genre, dateSortie, prix);
        this.nbMaxJoueurs = nbMaxJoueurs;
        this.modeCoop = modeCoop;
    }

    @Override
    public void afficherDetails() {
        System.out.println("[Multijoueurs] " + getTitre() + " - Nombre de joueurs max " + nbMaxJoueurs + "h");
    }

    @Override
    public boolean connecterServeur() {
        return true;
    }

    @Override
    public int getPingMoyen() {
        return 25;
    }
}