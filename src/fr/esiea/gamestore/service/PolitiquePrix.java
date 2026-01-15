/**
 * Contient la logique métier et les services de l'application.
 * <p>
 * C'est ici que sont gérés les achats, les calculs de prix et les règles de remboursement.
 * </p>
 */
package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.Jeu;

import java.time.LocalDateTime;

/**
 * Interface pour définir les différentes stratégies de prix.
 * Répond à l'exigence de flexibilité et d'utilisation d'interfaces.
 */
public interface PolitiquePrix {
    // Calcule le prix final d'un jeu à une date donnée
    /**
     * Calcule le prix final d'un jeu à un instant T.
     * @param jeu Le jeu concerné.
     * @param date La date actuelle.
     * @return Le prix après application de la politique.
     */
    double calculerPrix(Jeu jeu, LocalDateTime date);
}

