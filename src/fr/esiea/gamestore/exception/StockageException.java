package fr.esiea.gamestore.exception;

/**
 * Exception personnalisée pour gérer les erreurs de lecture/écriture JSON.
 * Répond à l'exigence de robustesse du projet.
 */
public class StockageException extends Exception {
    public StockageException(String message) {
        super(message);
    }

    public StockageException(String message, Throwable cause) {
        super(message, cause);
    }
}