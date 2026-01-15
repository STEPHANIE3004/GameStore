/**
 * Contient les classes de données (POJO) représentant les entités du jeu.
 * <p>
 * Inclut les Jeux, les Utilisateurs, les Achats et les éléments de bibliothèque.
 * </p>
 */
package fr.esiea.gamestore.model;

/**
 * Interface définissant les capacités réseau d'un jeu.
 * <p>
 * Doit être implémentée par tout jeu proposant des fonctionnalités online
 * (Multi, MMO, etc.) pour gérer la connexion et le ping.
 * </p>
 */
public interface IEnLigne {
    boolean connecterServeur();
    int getPingMoyen();
}