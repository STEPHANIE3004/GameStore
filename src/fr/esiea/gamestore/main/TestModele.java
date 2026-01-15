package fr.esiea.gamestore.main;

import fr.esiea.gamestore.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Programme de test basique pour valider la structure des objets du modèle.
 * Vérifie l'héritage et le polymorphisme des classes {@link fr.esiea.gamestore.model.Jeu}.
 */
public class TestModele {
    public static void main(String[] args) {
        System.out.println("=== DÉBUT DES TESTS DU MODÈLE ===\n");

        // 1. TEST HÉRITAGE & POLYMORPHISME
        System.out.println("--- Test 1 : Création de jeux variés ---");

        Jeu jeu1 = new JeuSolo("The Witcher 3", "CD Projekt", "RPG", LocalDate.now(), 29.99, 100, true);
        Jeu jeu2 = new JeuMulti("Counter Strike 2", "Valve", "FPS", LocalDate.now(), 0.00, 10, false);
        Jeu jeu3 = new JeuAbonnement("World of Warcraft", "Blizzard", "MMO", LocalDate.now(), 14.99, 12.99);

        // On met tout dans une liste de "Jeu" (Preuve que le polymorphisme fonctionne)
        List<Jeu> catalogue = new ArrayList<>();
        catalogue.add(jeu1);
        catalogue.add(jeu2);
        catalogue.add(jeu3);

        for (Jeu j : catalogue) {
            // Chaque jeu doit afficher ses détails spécifiques (Override)
            System.out.print("Affichage polymorphe : ");
            j.afficherDetails();
        }

        // 2. TEST INTERFACE (IEnLigne)
        System.out.println("\n--- Test 2 : Vérification Interface IEnLigne ---");
        if (jeu2 instanceof IEnLigne) {
            System.out.println("✅ " + jeu2.getTitre() + " est bien un jeu en ligne.");
            IEnLigne onlineGame = (IEnLigne) jeu2;
            System.out.println("   Ping simulé : " + onlineGame.getPingMoyen() + "ms");
        } else {
            System.out.println("❌ Erreur : CS2 devrait être en ligne.");
        }

        if (!(jeu1 instanceof IEnLigne)) {
            System.out.println("✅ " + jeu1.getTitre() + " n'est PAS un jeu en ligne (Correct).");
        }

        // 3. TEST UTILISATEUR & ACHAT
        System.out.println("\n--- Test 3 : Achat et Bibliothèque ---");
        Utilisateur user = new Utilisateur("TesterPro", "test@esiea.fr", "1234");

        // Simulation d'un achat
        Achat nouvelAchat = new Achat(jeu1, 29.99);
        user.ajouterAchat(nouvelAchat);

        // Vérifications
        System.out.println("Achats dans l'historique : " + user.getHistoriqueAchats().size() + " (Attendu: 1)"); // Si tu as ajouté le getter
        System.out.println("Jeux dans la bibliothèque : " + user.getBibliotheque().size() + " (Attendu: 1)");

        if (user.possedeJeu(jeu1)) {
            System.out.println("✅ L'utilisateur possède bien 'The Witcher 3'");
        } else {
            System.out.println("❌ Erreur : Le jeu n'est pas trouvé dans la bibliothèque.");
        }

        // 4. TEST PROGRESSION (Robustesse)
        System.out.println("\n--- Test 4 : Mise à jour Progression ---");
        LibraryItem item = user.getBibliotheque().get(0);

        System.out.println("Progression initiale : " + item.getProgression() + "%");

        item.setProgression(50);
        System.out.println("Progression à 50 : " + item.getProgression() + "% (Attendu: 50)");

        item.setProgression(150); // Test limite
        System.out.println("Tentative set 150 : " + item.getProgression() + "% (Attendu: 100 - bloqué par la logique)");

        System.out.println("\n=== FIN DES TESTS ===");
    }
}