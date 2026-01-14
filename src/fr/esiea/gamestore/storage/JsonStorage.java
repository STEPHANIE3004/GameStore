package fr.esiea.gamestore.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import fr.esiea.gamestore.exception.StockageException;
import java.io.File;
import java.io.IOException;

/**
 * Classe générique pour la gestion de la persistance JSON.
 * @param <T> Le type d'objet (AppData, Utilisateur, etc.)
 */
public class JsonStorage<T> { // <T> active la généricité
    private final ObjectMapper mapper;

    public JsonStorage() {
        this.mapper = new ObjectMapper();
        // Module nécessaire pour gérer les dates (ex: date d'inscription)
        this.mapper.registerModule(new JavaTimeModule());
    }

    // Sauvegarde les données dans le fichier JSON
    public void sauvegarder(String chemin, T donnees) throws StockageException {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(chemin), donnees);
        } catch (IOException e) {
            throw new StockageException("Erreur lors de l'écriture du fichier JSON", e);
        }
    }

    // Lit depuis le fichier JSON
    public T charger(String chemin, Class<T> type) throws StockageException {
        try {
            File fichier = new File(chemin);
            if (!fichier.exists()) return null;
            return mapper.readValue(fichier, type);
        } catch (IOException e) {
            throw new StockageException("Erreur lors de la lecture du fichier JSON", e);
        }
    }
}