package fr.esiea.gamestore.model;

import java.io.Serializable;

public class LibraryItem implements Serializable {
    private Jeu jeu;
    private float tempsJeuHeures;
    private int progressionPourcentage;

    public LibraryItem(Jeu jeu) {
        this.jeu = jeu;
        this.tempsJeuHeures = 0.0f;
        this.progressionPourcentage = 0;
    }

    public void ajouterTempsJeu(float heures) {
        this.tempsJeuHeures += heures;
    }

    public void setProgression(int pourcentage) {
        if (pourcentage > 100) this.progressionPourcentage = 100;
        else if (pourcentage < 0) this.progressionPourcentage = 0;
        else this.progressionPourcentage = pourcentage;
    }

    public Jeu getJeu() { return jeu; }
    public int getProgression() { return progressionPourcentage; }
    public float getTempsJeu() { return tempsJeuHeures; }
}