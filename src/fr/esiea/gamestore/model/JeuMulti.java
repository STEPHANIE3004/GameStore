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
 * Représente un jeu multijoueur.
 * <p>
 * Précise le nombre maximum de joueurs simultanés et si le jeu est coopératif
 * ou compétitif. Implémente souvent des fonctionnalités en ligne.
 * </p>
 */
public class JeuMulti extends Jeu implements IEnLigne {
    private int maxJoueurs;
    private boolean modeCoop;

    public JeuMulti() {
        super();
    }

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
    @JsonIgnore
    public int getPingMoyen() { return 25; }

    public int getNombreJoueursMax() {
        return maxJoueurs;
    }
    public void setNombreJoueursMax(int nombreJoueursMax) {
        this.maxJoueurs = nombreJoueursMax;
    }
    public boolean isCrossPlatform() {
        return modeCoop;
    }
    public void setCrossPlatform(boolean crossPlatform) {
        this.modeCoop = crossPlatform;
    }
}