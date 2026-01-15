/**
 * Contient les classes de données (POJO) représentant les entités du jeu.
 * <p>
 * Inclut les Jeux, les Utilisateurs, les Achats et les éléments de bibliothèque.
 * </p>
 */
package fr.esiea.gamestore.model;

import java.time.LocalDate;

/**
 * Représente un jeu conçu pour une expérience solo.
 * <p>
 * Ajoute des informations spécifiques comme la durée de vie estimée
 * et la présence d'un mode histoire.
 * </p>
 */
public class JeuSolo extends Jeu {
    private int dureeVieEstimee;
    private boolean modeHistoire;

    public JeuSolo() {
        super();
    }

    // ATTENTION : J'appelle bien la variable "studio" ici pour qu'elle corresponde au super(..., studio, ...)
    public JeuSolo(String titre, String studio, String genre, LocalDate dateSortie, double prix, int dureeVie, boolean histoire) {
        super(titre, studio, genre, dateSortie, prix);
        this.dureeVieEstimee = dureeVie;
        this.modeHistoire = histoire;
    }

    @Override
    public void afficherDetails() {
        System.out.println("[SOLO] " + getTitre() + " - Durée: " + dureeVieEstimee + "h");
    }

    public int getDureeVieEstimee() {
        return dureeVieEstimee;
    }
    public void setDureeVieEstimee(int dureeVieEstimee) {
        this.dureeVieEstimee = dureeVieEstimee;
    }
    public boolean isModeHistoire() {
        return modeHistoire;
    }
    public void setModeHistoire(boolean modeHistoire) {
        this.modeHistoire = modeHistoire;
    }

}