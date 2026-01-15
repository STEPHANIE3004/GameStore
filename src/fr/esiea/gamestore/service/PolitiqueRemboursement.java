/**
 * Contient la logique métier et les services de l'application.
 * <p>
 * C'est ici que sont gérés les achats, les calculs de prix et les règles de remboursement.
 * </p>
 */
package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.Achat;
import java.time.LocalDateTime;

/**
 * Interface pour gérer les conditions de remboursement.
 * Défi 2 : Permettre le remboursement d'un jeu sous certaines conditions.
 */
public interface PolitiqueRemboursement {
    // Vérifie si un achat est éligible au remboursement
    /**
     * Vérifie si un achat peut être remboursé.
     * @param achat L'achat concerné.
     * @param dateCourante La date de la demande.
     * @return true si le remboursement est autorisé.
     */
    boolean peutRembourser(Achat achat, LocalDateTime dateCourante);
}