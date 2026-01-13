package fr.esiea.gamestore.model;

import java.time.LocalDate;

public class JeuIndependant extends Jeu {
    private String nomDeveloppeur;
    private boolean earlyAccess;

    public JeuIndependant(String titre, String studio, String genre, LocalDate dateSortie, double prix, boolean earlyAccess) {
        super(titre, studio, genre, dateSortie, prix);
        this.nomDeveloppeur = studio;
        this.earlyAccess = earlyAccess;
    }

    @Override
    public void afficherDetails() {
        System.out.println("[INDIE] " + getTitre() + (earlyAccess ? " (Accès Anticipé)" : ""));
    }
}