/**
 * Contient les classes de données (POJO) représentant les entités du jeu.
 * <p>
 * Inclut les Jeux, les Utilisateurs, les Achats et les éléments de bibliothèque.
 * </p>
 */
package fr.esiea.gamestore.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Regroupe les utilisateurs et le catalogue pour une sauvegarde unique.
 */
public class AppData {
    // Liste des utilisateurs inscrits
    private List<Utilisateur> utilisateurs = new ArrayList<>();

    // Catalogue complet des jeux
    private List<Jeu> catalogue = new ArrayList<>();

    // Constructeurs
    public AppData() {}

    // Getters et Setters (Nécessaires pour la sérialisation Jackson)
    public List<Utilisateur> getUtilisateurs() { return utilisateurs; }
    public void setUtilisateurs(List<Utilisateur> utilisateurs) { this.utilisateurs = utilisateurs; }

    public List<Jeu> getCatalogue() { return catalogue; }
    public void setCatalogue(List<Jeu> catalogue) { this.catalogue = catalogue; }
}