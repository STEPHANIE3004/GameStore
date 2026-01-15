package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.Jeu;
import java.time.LocalDateTime;

/**
 * Stratégie de tarification standard.
 * <p>
 * Cette implémentation de {@link PolitiquePrix} retourne simplement le prix de base du jeu,
 * sans appliquer aucune réduction.
 * </p>
 */
public class PrixSansPromotion implements PolitiquePrix {
    @Override
    public double calculerPrix(Jeu jeu, LocalDateTime date) {
        // Retourne le prix de base sans modification
        return jeu.getPrix();
    }
}