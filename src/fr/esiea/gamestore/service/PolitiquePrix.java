package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.Jeu;
import java.time.LocalDateTime;

/**
 * Interface pour définir les différentes stratégies de prix.
 * Répond à l'exigence de flexibilité et d'utilisation d'interfaces.
 */
public interface PolitiquePrix {
    // Calcule le prix final d'un jeu à une date donnée
    double calculerPrix(Jeu jeu, LocalDateTime date);
}

