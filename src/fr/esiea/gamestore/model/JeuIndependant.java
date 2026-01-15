package fr.esiea.gamestore.model;

import java.time.LocalDate;

public class JeuIndependant extends Jeu {
    private String badgeDeveloppeur; // Ex: "Solo Dev", "Small Team"

    // Constructeur vide (Jackson)
    public JeuIndependant() {
        super();
    }

    public JeuIndependant(String titre, String studio, String genre, LocalDate dateSortie, double prix, String badge) {
        super(titre, studio, genre, dateSortie, prix);
        this.badgeDeveloppeur = badge;
    }

    @Override
    public void afficherDetails() {
        System.out.println("[INDE] " + getTitre() + " (Badge: " + badgeDeveloppeur + ")");
    }

    // Getters & Setters
    public String getBadgeDeveloppeur() { return badgeDeveloppeur; }
    public void setBadgeDeveloppeur(String badgeDeveloppeur) { this.badgeDeveloppeur = badgeDeveloppeur; }
}