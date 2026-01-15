/**
 * Classes utilitaires génériques (Tri, Formatage...).
 */
package fr.esiea.gamestore.utils;

import fr.esiea.gamestore.model.Jeu;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Classe générique pour gérer des listes de Jeux.
 * &lt;T extends Jeu&gt; signifie : "Cette classe travaille avec n'importe quel objet,
 * tant que c'est un Jeu ou un de ses enfants".
 */
public class CatalogueUtils<T extends Jeu> {

    // Trie une liste de jeux par prix croissant
    public void trierParPrix(List<T> liste) {
        Collections.sort(liste, new Comparator<T>() {
            @Override
            public int compare(T j1, T j2) {
                return Double.compare(j1.getPrix(), j2.getPrix());
            }
        });
    }

    // Trie une liste de jeux par ordre alphabétique
    public void trierParTitre(List<T> liste) {
        Collections.sort(liste, new Comparator<T>() {
            @Override
            public int compare(T j1, T j2) {
                return j1.getTitre().compareToIgnoreCase(j2.getTitre());
            }
        });
    }
}