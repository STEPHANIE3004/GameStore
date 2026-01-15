package fr.esiea.gamestore.logging;

import java.io.InputStream;
import java.util.logging.*;

/**
 * Classe utilitaire pour la configuration du système de journalisation (Logging).
 * <p>
 * Elle configure le format des logs et définit le fichier de sortie (ex: application.log).
 * Elle permet d'éviter l'affichage trop verbeux dans la console.
 * </p>
 */
public class AppLogger {
    public static void setup() {
        try {
            InputStream stream = AppLogger.class.getClassLoader().getResourceAsStream("logging.properties");
            if (stream != null) {
                LogManager.getLogManager().readConfiguration(stream);
                Logger.getGlobal().info("Configuration du logger chargée avec succès !");
            }
            else {
                System.err.println("Fichier logging properties introuvable !");
            }
        }
        catch (Exception e) {
            System.err.println("Erreur lors du chargement du Logger : " + e.getMessage());
        }
    }
}