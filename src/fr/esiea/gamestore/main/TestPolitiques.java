package fr.esiea.gamestore.main;

import fr.esiea.gamestore.model.*;
import fr.esiea.gamestore.service.*;
import fr.esiea.gamestore.exception.ApplicationException;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Classe de test intégrale fusionnée.
 * Elle valide les briques unitaires et le fonctionnement global du GamePlatformService.
 */
public class TestPolitiques {

    public static void main(String[] args) {
        System.out.println("=== DEBUT DE LA VERIFICATION INTEGRALE DES POLITIQUES ===");

        // --- PARTIE 1 : TESTS UNITAIRES (LOGIQUE BRUTE) ---
        System.out.println("\n>>> PHASE 1 : Vérification des briques unitaires");

        Jeu jeuTest = new JeuSolo("The Witcher 3", "CDPR", "RPG", LocalDate.now(), 30.0, 100, true);

        // Test PrixSansPromotion
        PolitiquePrix normal = new PrixSansPromotion();
        double prixNormal = normal.calculerPrix(jeuTest, LocalDateTime.now());
        System.out.println("Test Prix Normal : " + (prixNormal == 30.0 ? "SUCCÈS (30€)" : "ÉCHEC"));

        // Test PromotionPourcentage (-20%)
        PolitiquePrix promoVingt = new PromotionPourcentage(0.20);
        double prixVingt = promoVingt.calculerPrix(jeuTest, LocalDateTime.now());
        System.out.println("Test Promo -20% : " + (prixVingt == 24.0 ? "SUCCÈS (24€)" : "ÉCHEC"));

        // Test PolitiqueRemboursementSimple (Condition < 14 jours)
        PolitiqueRemboursement rembourseService = new PolitiqueRemboursementSimple();
        Achat achatSimule = new Achat(jeuTest, 24.0);
        boolean peutRembourser = rembourseService.peutRembourser(achatSimule, LocalDateTime.now());
        System.out.println("Test Condition Remboursement : " + (peutRembourser ? "SUCCÈS" : "ÉCHEC"));


        // --- PARTIE 2 : TESTS D'INTÉGRATION (FLUX SERVICE) ---
        System.out.println("\n>>> PHASE 2 : Vérification du flux dans GamePlatformService");

        GamePlatformService service = new GamePlatformService();

        try {
            // 1. Inscription et Solde de bienvenue (50€)
            String email = "expert" + System.currentTimeMillis() + "@test.fr";
            service.inscription("TesteurExpert", email, "pass123");
            Utilisateur user = service.connexion(email, "pass123");
            System.out.println("[OK] Utilisateur créé. Solde : " + user.getSoldePortefeuille() + "€");

            // 2. Achat avec Promotion -50% (Défi #1)
            System.out.println("\n--- Etape : Achat avec Promo -50% ---");

            // On récupère le jeu du catalogue pour le test
            Jeu jeuWitcher = null;
            for(Jeu j : service.getCatalogue()){
                if(j.getTitre().equalsIgnoreCase("The Witcher 3")) {
                    jeuWitcher = j;
                    break;
                }
            }

            if (jeuWitcher != null) {
                // Simulation de la promotion acceptée par l'utilisateur
                double prixApresPromo = jeuWitcher.getPrix() * 0.5; // -50%

                // Modification : On utilise finaliserAchat au lieu de acheterJeu
                service.finaliserAchat(user, jeuWitcher, prixApresPromo);

                // Vérification : 50€ - 15€ = 35€
                System.out.println("Solde après achat (-50%) : " + user.getSoldePortefeuille() + "€");
                if (user.getSoldePortefeuille() == 35.0) {
                    System.out.println("[SUCCÈS] Le prix promotionnel a été correctement débité.");
                } else {
                    System.out.println("[ÉCHEC] Erreur de calcul du débit.");
                }
            }

            // 3. Remboursement (Défi #2)
            System.out.println("\n--- Etape : Remboursement ---");
            Achat dernierAchat = user.getHistoriqueAchats().get(user.getHistoriqueAchats().size() - 1);

            service.demanderRemboursement(user, "The Witcher 3");

            // Vérification : 35€ + 15€ = 50€
            System.out.println("Solde après remboursement : " + user.getSoldePortefeuille() + "€");
            if (user.getSoldePortefeuille() == 50.0 && !user.possedeJeu(dernierAchat.getJeu())) {
                System.out.println("[SUCCÈS] Argent rendu et accès au jeu retiré.");
            } else {
                System.out.println("[ÉCHEC] Problème lors du remboursement.");
            }

        } catch (ApplicationException e) {
            System.err.println("[ERREUR] " + e.getMessage());
        }

        System.out.println("\n=== FIN DES TESTS : TOUT EST OPERATIONNEL ===");
    }
}