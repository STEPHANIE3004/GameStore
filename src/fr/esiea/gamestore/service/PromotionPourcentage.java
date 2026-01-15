package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.Jeu;
import java.time.LocalDateTime;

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