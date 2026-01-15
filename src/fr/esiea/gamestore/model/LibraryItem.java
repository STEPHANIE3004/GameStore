/**
 * Contient les classes de données (POJO) représentant les entités du jeu.
 * <p>
 * Inclut les Jeux, les Utilisateurs, les Achats et les éléments de bibliothèque.
 * </p>
 */
package fr.esiea.gamestore.model;

import java.io.Serializable;

/**
 * Représente un jeu possédé par un utilisateur, avec sa progression.
 * Associe un objet {@link Jeu} à des données de joueur (temps de jeu, % fini).
 */
public class LibraryItem implements Serializable {
    private Jeu jeu;
    private float tempsJeuHeures;
    private int progressionPourcentage;

    // 1. Constructeur vide (OBLIGATOIRE pour Jackson)
    public LibraryItem() {
    }

    // 2. Constructeur normal
    public LibraryItem(Jeu jeu) {
        this.jeu = jeu;
        this.tempsJeuHeures = 0.0f;
        this.progressionPourcentage = 0;
    }

    // --- MÉTHODES MÉTIER ---

    /**
     * Ajoute du temps de jeu au compteur existant.
     * @param heures Le nombre d'heures à ajouter (peut être décimal).
     */
    public void ajouterTempsJeu(float heures) {
        this.tempsJeuHeures += heures;
    }

    // --- GETTERS ET SETTERS (Indispensables pour Jackson) ---

    public Jeu getJeu() { return jeu; }
    public void setJeu(Jeu jeu) { this.jeu = jeu; }

    public int getProgression() { return progressionPourcentage; }
    public void setProgression(int pourcentage) {
        if (pourcentage > 100) this.progressionPourcentage = 100;
        else if (pourcentage < 0) this.progressionPourcentage = 0;
        else this.progressionPourcentage = pourcentage;
    }

    public float getTempsJeu() { return tempsJeuHeures; }
    public void setTempsJeu(float tempsJeuHeures) { this.tempsJeuHeures = tempsJeuHeures; }
}