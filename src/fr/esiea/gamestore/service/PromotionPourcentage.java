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
 * Stratégie de tarification appliquant une réduction en pourcentage.
 * <p>
 * Exemple : Une instance créée avec 20.0 appliquera -20% sur le prix du jeu.
 * </p>
 */
public class PromotionPourcentage implements PolitiquePrix {
    private double taux; // Par exemple 0.20 pour 20% de réduction

    public PromotionPourcentage(double taux) {
        this.taux = taux;
    }

    @Override
    public double calculerPrix(Jeu jeu, LocalDateTime date) {
        // Applique la réduction sur le prix d'origine [cite: 17, 44]
        return jeu.getPrix() * (1 - taux);
    }
}