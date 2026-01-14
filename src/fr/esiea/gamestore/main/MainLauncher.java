package fr.esiea.gamestore;
import fr.esiea.gamestore.service.GamePlatformService;
import java.util.Scanner;

public class MainLauncher {

    public static void main(String[] args) {
        GamePlatformService service = new GamePlatformService();
        Scanner scanner = new Scanner(System.in);

        // Variable de contrôle pour maintenir l'application ouverte
        boolean enCours = true;

        System.out.println("========================================");
        System.out.println("    BIENVENUE SUR LA PLATEFORME GAME    ");
        System.out.println("========================================");

        while (enCours) {
            System.out.print("\nEntrez une commande (--c, --i, --b, --exit) : ");
            String commande = scanner.nextLine().trim();

            switch (commande) {

                case "--c": // Cas de la CONNEXION
                    System.out.println("[ACTION] Tentative de connexion...");
                    break;

                case "--i": // Cas de l'INSCRIPTION
                    System.out.println("[ACTION] Création d'un nouveau compte...");
                    break;

                case "--b": // Cas de la BIBLIOTHÈQUE / CATALOGUE
                    System.out.println("[ACTION] Affichage du catalogue de jeux...");
                    break;

                case "--exit": // Cas de la FERMETURE
                    System.out.println("Merci d'avoir utilisé GameStore. Fermeture...");
                    // On change l'état de la variable pour briser la boucle while
                    enCours = false;
                    break;

                default: // Cas où la commande n'est pas reconnue
                    System.out.println("Erreur : Commande '" + commande + "' inconnue.");
                    System.out.println("Utilisez --c (connexion), --i (inscription), --b (catalogue) ou --exit.");
                    break;
            }
        }

        scanner.close();
        System.out.println("Application arrêtée avec succès.");
    }
}
