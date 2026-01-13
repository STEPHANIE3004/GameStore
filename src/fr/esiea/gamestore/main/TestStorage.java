import com.fasterxml.jackson.annotation.JsonSubTypes; // Import vital
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import fr.esiea.gamestore.storage.JsonStorage;
import fr.esiea.gamestore.model.*;
import java.io.File;
import java.time.LocalDate;

public class TestStorage {
    public static void main(String[] args) {
        System.out.println("=== TEST PERSISTANCE JSON (JACKSON) ===");

        try {
            // 1. Préparation des données
            System.out.println("1. Création des données en mémoire...");
            AppData data = new AppData();

            Jeu jeu1 = new JeuSolo("The Witcher 3", "CD Projekt", "RPG", LocalDate.of(2015, 5, 19), 29.99, 100, true);
            Jeu jeu2 = new JeuMulti("Valorant", "Riot", "FPS", LocalDate.now(), 0.0, 10, true);

            data.getCatalogue().add(jeu1);
            data.getCatalogue().add(jeu2);

            Utilisateur user = new Utilisateur("SauvegardeMan", "save@test.fr", "1234");
            user.ajouterAchat(new Achat(jeu1, 29.99));
            data.getUtilisateurs().add(user);

            // 2. Sauvegarde
            JsonStorage<AppData> storage = new JsonStorage<>();
            String fichierTest = "test_donnees.json";

            System.out.println("2. Sauvegarde dans " + fichierTest + "...");
            storage.sauvegarder(fichierTest, data);

            File f = new File(fichierTest);
            if(f.exists()) {
                System.out.println("   ✅ Fichier créé avec succès (" + f.length() + " octets).");
            } else {
                System.out.println("   ❌ Erreur : Fichier non trouvé.");
            }

            // 3. Chargement (Preuve que ça marche)
            System.out.println("3. Chargement des données depuis le fichier...");
            AppData dataChargee = storage.charger(fichierTest, AppData.class);

            if (dataChargee != null) {
                int nbJeux = dataChargee.getCatalogue().size();
                int nbUsers = dataChargee.getUtilisateurs().size();

                System.out.println("   Données chargées :");
                System.out.println("   - Jeux dans le catalogue : " + nbJeux + " (Attendu: 2)");
                System.out.println("   - Utilisateurs : " + nbUsers + " (Attendu: 1)");

                // Vérification du polymorphisme
                Jeu j = dataChargee.getCatalogue().get(0);
                System.out.println("   - Premier jeu récupéré : " + j.getTitre() + " (" + j.getClass().getSimpleName() + ")");

                if (nbJeux == 2 && nbUsers == 1) {
                    System.out.println("✅ SUCCÈS TOTAL : Lecture/Écriture fonctionnelle.");
                }
            } else {
                System.out.println("❌ Erreur : Données nulles.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ ECHEC DU TEST : " + e.getMessage());
        }
    }
}