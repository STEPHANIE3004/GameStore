package fr.esiea.gamestore.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Conteneur de données pour la persistance JSON.
 * Regroupe les utilisateurs et le catalogue pour une sauvegarde unique.
 */
public class AppData {
    // Liste des utilisateurs inscrits (Exigence 2)
    private List<Utilisateur> utilisateurs = new ArrayList<>();

    // Catalogue complet des jeux (Exigence 1)
    private List<JeuVideo> catalogue = new ArrayList<>();

    // Constructeurs
    public AppData() {}

    // Getters et Setters (Nécessaires pour la sérialisation Jackson)
    public List<Utilisateur> getUtilisateurs() { return utilisateurs; }
    public void setUtilisateurs(List<Utilisateur> utilisateurs) { this.utilisateurs = utilisateurs; }

    public List<JeuVideo> getCatalogue() { return catalogue; }
    public void setCatalogue(List<JeuVideo> catalogue) { this.catalogue = catalogue; }
}