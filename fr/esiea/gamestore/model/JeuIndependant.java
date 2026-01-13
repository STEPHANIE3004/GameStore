package fr.esiea.gamestore.model;

import java.time.LocalDate;

public class JeuIndependant {
    private String nomDeveloppeur;
    private boolean earlyAccess;

    public JeuIndependant(String titre, String studioDeveloppement, String genre, LocalDate dateSortie, Double prix, String nomDeveloppeur, boolean earlyAccess) {
        super(titre, studioDeveloppement, genre, dateSortie, prix);
        this.nomDeveloppeur = nomDeveloppeur;
        this.earlyAccess = earlyAccess;
    }

    public void afficherDetails() {
        System.out.println("[INDEPENDANT] " + getTitre() +(earlyAccess ? " (Accès anticipé)" : ""));
    }
}