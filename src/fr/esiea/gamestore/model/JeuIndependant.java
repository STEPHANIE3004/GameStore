/**
 * Contient les classes de données (POJO) représentant les entités du jeu.
 * <p>
 * Inclut les Jeux, les Utilisateurs, les Achats et les éléments de bibliothèque.
 * </p>
 */
package fr.esiea.gamestore.model;

import java.time.LocalDate;

/**
 * Représente un jeu indépendant ("Indie").
 * <p>
 * Met en avant le nom du développeur ou du petit studio via un badge spécifique.
 * </p>
 */
public class JeuIndependant extends Jeu {
    private String badgeDeveloppeur;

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
    public String getBadgeDeveloppeur() {
        return badgeDeveloppeur;
    }
    public void setBadgeDeveloppeur(String badgeDeveloppeur) {
        this.badgeDeveloppeur = badgeDeveloppeur;
    }
}