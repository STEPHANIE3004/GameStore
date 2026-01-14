package fr.esiea.gamestore.model;

import java.io.Serializable;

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