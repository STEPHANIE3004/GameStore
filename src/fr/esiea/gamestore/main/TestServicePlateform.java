package fr.esiea.gamestore.main;

import fr.esiea.gamestore.logging.AppLogger;
import fr.esiea.gamestore.model.*;
import fr.esiea.gamestore.service.GamePlatformService;

import java.time.LocalDate;

public class TestServicePlateform {
    public static void main (String[] args) {
        AppLogger.setup();
        System.out.println("==== Test service platform ====");

        AppData mockData = new AppData();
        GamePlatformService service = new GamePlatformService(mockData);
        Jeu eldenRing = new JeuSolo("Elden Ring", "FromSoft", "RPG", LocalDate.now(), 59.99, 100, true);

        try {
            System.out.println("\n--- 1. Inscription ---");
            service.inscrire("PlayerOne", "p1@mail.com", "pass123");

            System.out.println("\n--- 2. Connexion ---");
            service.connecter("PlayerOne", "pass123");

            if (service.estConnecte()) {
                System.out.println("Utilisateur connecté : " + service.getUtilisateurConnecte().getPseudo());
            }

            System.out.println("\n--- 3. Achat ---");
            service.acheterJeu(eldenRing, 59.99);
            System.out.println("Achat effectué");

            try {
                service.acheterJeu(eldenRing, 59.99);
            }
            catch (RuntimeException e) {
                System.out.println("Blocage doublon réussi : " + e.getMessage());
            }

            System.out.println("\n--- 4. Progression ---");
            service.mettreAJourProgression(eldenRing, 10, 2.5f);
            System.out.println("Progression mise à jour");

            service.deconnecter();
            System.out.println("\n Déconnecté");
        }
        catch (Exception e) {
            System.err.println("Erreur inattendue : " + e.getMessage());
            e.printStackTrace();
        }
    }
}