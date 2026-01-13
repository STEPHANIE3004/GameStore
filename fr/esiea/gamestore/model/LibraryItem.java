package fr.esiea.gamestore.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

public class LibraryItem {
    private Jeu jeu;
    private float tempsJeuHeures;
    private int progressionPourcentage;

    public LibraryItem(Jeu jeu) {
        this.jeu = jeu;
        this.tempsJeuHeures = 0.0;
        this.progressionPourcentage = 0;
    }

    public void ajouterTempsJeu(float heures) {
        this.tempsJeuHeures = this.tempsJeuHeures + heures;
    }

    public void setProgressionPourcentage(int pourcentage) {
        if (pourcentage > 100) {
            this.progressionPourcentage = 100;
        }
        else if (pourcentage < 0) {
            this.progressionPourcentage = 0;
        }
        else {
            this.progressionPourcentage = progressionPourcentage;
        }
    }

    public Jeu getJeu() {
        return jeu;
    }

    public int getProgressionPourcentage() {
        return progressionPourcentage;
    }

    public float getTempsJeuHeures() {
        return tempsJeuHeures;
    }

}