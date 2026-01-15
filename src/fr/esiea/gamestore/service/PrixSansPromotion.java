package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.Jeu;
import java.time.LocalDateTime;

public class PrixSansPromotion implements PolitiquePrix {
    @Override
    public double calculerPrix(Jeu jeu, LocalDateTime date) {
        // Retourne le prix de base sans modification
        return jeu.getPrix();
    }
}