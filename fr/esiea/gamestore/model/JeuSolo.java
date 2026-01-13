package fr.esiea.gamestore.model;

import java.time.LocalDate;

public class JeuSolo extends Jeu {
    private int dureeVieEstimee;
    private boolean modeHistoire;
}

public JeuSolo(String titre, String studioDeveloppement, String genre, LocalDate dateSortie, double prix, int dureeVieEstimee, boolean modeHistoire) {
    super(titre, studio, genre, dateSortie, prix);
    this.dureeVieEstimee = dureeVieEstimee;
    this.modeHistoire = modeHistoire;
}

public void afficherDetails() {
    System.out.println("[SOLO] " + getTitre() + " - Durée " + dureeVieEstimee + "h");
}