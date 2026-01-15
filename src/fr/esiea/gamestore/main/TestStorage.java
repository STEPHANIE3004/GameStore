/**
 * Point d'entrée de l'application.
 * Contient le Launcher principal (CLI) et les classes de tests manuels.
 */
package fr.esiea.gamestore.main;

import fr.esiea.gamestore.logging.AppLogger;
import fr.esiea.gamestore.model.*;
import fr.esiea.gamestore.storage.JsonStorage;

import java.io.File;
import java.util.logging.Logger;

/**
 * Classe de test unitaire pour valider le fonctionnement du stockage JSON.
 * <p>
 * Vérifie la création du fichier, la sérialisation des objets et la relecture.
 * Ne fait pas partie de l'application finale utilisateur.
 * </p>
 */
public class TestStorage {

    private static final Logger LOGGER = Logger.getLogger(TestStorage.class.getName());

    public static void main(String[] args) {
        AppLogger.setup();
        LOGGER.info("=== TEST PERSISTANCE JSON (STATIC) ===");

        try {
            // 1. Création des données en mémoire
            LOGGER.info("1. Création des données en mémoire...");
            AppData data = new AppData();

            // Création d'un jeu et d'un utilisateur pour tester
            Jeu jeuTest = new JeuSolo("Test Game", "Studio", "Test", null, 10.0, 5, true);
            Utilisateur user = new Utilisateur("TestUser", "test@mail.com", "pass");
            user.ajouterAchat(new Achat(jeuTest, 10.0));

            data.getCatalogue().add(jeuTest);
            data.getUtilisateurs().add(user);

            // 2. Sauvegarde (VERSION STATIQUE)
            // On n'utilise plus 'new JsonStorage', mais la classe directement
            LOGGER.info("2. Sauvegarde...");
            JsonStorage.sauvegarder(data);

            // Vérification physique du fichier (Le nom est fixé dans JsonStorage désormais)
            File f = new File("donnees_gamestore.json");
            if(f.exists()) {
                System.out.println("✅ Fichier créé avec succès (" + f.length() + " octets).");
            } else {
                System.out.println("❌ Erreur : Fichier non trouvé.");
            }

            // 3. Chargement (VERSION STATIQUE)
            LOGGER.info("3. Chargement des données...");
            AppData dataChargee = JsonStorage.charger();

            if (dataChargee != null) {
                int nbJeux = dataChargee.getCatalogue().size();
                int nbUsers = dataChargee.getUtilisateurs().size();
                System.out.println("✅ Chargement réussi !");
                System.out.println("   -> Jeux : " + nbJeux);
                System.out.println("   -> Utilisateurs : " + nbUsers);
            }

        } catch (Exception e) {
            LOGGER.severe("❌ ECHEC DU TEST : " + e.getMessage());
            e.printStackTrace();
        }
    }
}