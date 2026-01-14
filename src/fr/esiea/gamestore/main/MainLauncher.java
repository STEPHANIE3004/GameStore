package fr.esiea.gamestore;

import fr.esiea.gamestore.service.GamePlatformService;
import fr.esiea.gamestore.logging.AppLogger;
import java.util.Scanner;

public class MainLauncher {

    public static void main(String[] args) {
        // Initialisation
        AppLogger.setup();
        GamePlatformService service = new GamePlatformService();
        Scanner scanner = new Scanner(System.in);
        boolean enCours = true;

        System.out.println("========================================");
        System.out.println("    BIENVENUE SUR GAMESTORE ESIEA       ");
        System.out.println("========================================");

        while (enCours) {
            System.out.print("\n Entrez votre commande (--h pour aide) > ");
            String commande = scanner.nextLine().trim().toLowerCase();

            switch (commande) {
                case "--c": // CRÉATION DE COMPTE (Inscription)
                    System.out.println("[Inscription]");
                    System.out.print("Pseudo : ");
                    String p = scanner.nextLine();
                    System.out.print("Email : ");
                    String e = scanner.nextLine();
                    System.out.print("Mot de passe : ");
                    String m = scanner.nextLine();
                    service.inscrire(p, e, m);
                    System.out.println("Succès : Compte créé.");
                    break;

                case "--i": // CONNEXION (Identification)
                    System.out.println("[Connexion]");
                    System.out.print("Pseudo : ");
                    String login = scanner.nextLine();
                    System.out.print("Mot de passe : ");
                    String pass = scanner.nextLine();
                    service.connecter(login, pass);
                    break;

                case "--a": // AFFICHAGE BIBLIOTHÈQUE
                    System.out.println("[Bibliothèque] Liste de vos jeux :");
                    // TODO: Appeler une méthode de service pour lister les jeux possédés
                    break;

                case "--g": // AFFICHAGE CATALOGUE
                    System.out.println("[Catalogue] Jeux disponibles à l'achat :");
                    // TODO: Appeler une méthode de service pour lister tous les jeux du magasin
                    break;

                case "--b": // ACHAT OU AJOUT
                    System.out.println("[Achat] Quel jeu souhaitez-vous acheter ?");
                    String nomJeu = scanner.nextLine();
                    // TODO: service.acheterJeu(nomJeu, prix);
                    break;

                case "--p": // MISE À JOUR PROGRESSION
                    System.out.println("[Progression] Mise à jour de votre temps de jeu...");
                    // TODO: Demander le nom du jeu et le nouveau score
                    break;

                case "--h": // HELP
                    afficherAide();
                    break;

                case "--exit":
                    System.out.println("Fermeture de GameStore, à la prochaine...");
                    enCours = false;
                    break;

                default:
                    System.out.println("Erreur : Commande '" + commande + "' inconnue.");
                    System.out.println("Tapez --h pour voir la liste des commandes.");
                    break;
            }
        }
        scanner.close();
    }

    private static void afficherAide() {
        System.out.println("\n--- AIDE - COMMANDES DISPONIBLES ---");
        System.out.println("--c : Création de compte (Inscription)");
        System.out.println("--i : Connexion (Identification)");
        System.out.println("--a : Affichage de votre bibliothèque");
        System.out.println("--g : Affichage du catalogue général");
        System.out.println("--b : Achat ou ajout d'un jeu");
        System.out.println("--p : Mise à jour de la progression");
        System.out.println("--h : Afficher cette aide");
        System.out.println("--exit : Quitter l'application");
        System.out.println("------------------------------------\n");
    }
}