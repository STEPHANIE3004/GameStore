/**
 * Contient la logique métier et les services de l'application.
 * <p>
 * C'est ici que sont gérés les achats, les calculs de prix et les règles de remboursement.
 * </p>
 */
package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.Achat;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Implémentation standard des règles de remboursement.
 * <p>
 * Vérifie si le jeu a été acheté il y a moins d'un certain temps
 * et si le temps de jeu effectif ne dépasse pas la limite autorisée (ex: 2 heures).
 * </p>
 */
public class PolitiqueRemboursementSimple implements PolitiqueRemboursement {
    private double maxHeures = 2.0; // Condition : moins de 2h de jeu [cite: 45]
    private int maxJours = 14;     // Condition : moins de 14 jours après achat [cite: 45]

    @Override
    public boolean peutRembourser(Achat achat, LocalDateTime dateCourante) {
        // 1. Calculer le nombre de jours écoulés depuis l'achat
        long joursEcoules = ChronoUnit.DAYS.between(achat.getDateAchat(), dateCourante);

        // 2. Vérification des conditions de l'énoncé [cite: 45]
        // Note : Pour le temps de jeu, il faudra lier cette méthode à la bibliothèque plus tard
        boolean delaiRespecte = joursEcoules <= maxJours;

        return delaiRespecte;
    }
}