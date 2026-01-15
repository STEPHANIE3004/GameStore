/**
 * Gère la persistance des données.
 * <p>
 * Contient les classes nécessaires pour sauvegarder et charger l'état de l'application
 * dans des fichiers (JSON).
 * </p>
 */
package fr.esiea.gamestore.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import fr.esiea.gamestore.exception.StockageException;
import fr.esiea.gamestore.model.AppData; // On cible AppData directement

import java.io.File;
import java.io.IOException;

/**
 * Classe utilitaire statique pour la gestion de la persistance JSON.
 * Elle est maintenant spécifique à AppData pour simplifier le Service.
 */
public class JsonStorage {

    // 1. On définit le fichier ici (plus besoin de le passer en paramètre)
    private static final String CHEMIN_FICHIER = "donnees_gamestore.json";

    // 2. Le Mapper est static pour être partagé
    private static final ObjectMapper mapper = new ObjectMapper();

    static {
        // Bloc d'initialisation statique pour le module de dates
        mapper.registerModule(new JavaTimeModule());
    }

    // Constructeur privé pour empêcher le 'new JsonStorage()'
    private JsonStorage() {}

    // --- MÉTHODES STATIQUES (Ce que ton Service attend) ---

    // Sauvegarde AppData
    /**
     * Sauvegarde l'état complet de l'application dans un fichier JSON.
     * @param donnees L'objet racine contenant tout le catalogue et les utilisateurs.
     * @throws StockageException En cas d'erreur d'écriture (disque plein, droits...).
     */
    public static void sauvegarder(AppData donnees) throws StockageException {
        try {
            // On écrit directement dans le fichier défini en haut
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(CHEMIN_FICHIER), donnees);
        } catch (IOException e) {
            throw new StockageException("Erreur lors de l'écriture du fichier JSON : " + e.getMessage());
        }
    }

    // Charge AppData
    /**
     * Charge les données depuis le fichier JSON par défaut.
     * @return L'objet AppData reconstruit.
     * @throws StockageException Si le fichier est corrompu ou illisible.
     */
    public static AppData charger() throws StockageException {
        try {
            File fichier = new File(CHEMIN_FICHIER);
            if (!fichier.exists()) {
                // Si le fichier n'existe pas, on renvoie un AppData vide ou on lance une exception
                // Ici, on lance une exception pour que le Service crée la base vide
                throw new StockageException("Fichier introuvable");
            }
            return mapper.readValue(fichier, AppData.class);
        } catch (IOException e) {
            throw new StockageException("Erreur lors de la lecture du fichier JSON : " + e.getMessage());
        }
    }
}