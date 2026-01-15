package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.Achat;
import java.time.LocalDateTime;

/**
 * Interface pour gérer les conditions de remboursement.
 * Défi 2 : Permettre le remboursement d'un jeu sous certaines conditions.
 */
public interface PolitiqueRemboursement {
    // Vérifie si un achat est éligible au remboursement
    boolean peutRembourser(Achat achat, LocalDateTime dateCourante);
}