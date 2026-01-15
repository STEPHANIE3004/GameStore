/**
 * Regroupe toutes les exceptions personnalisées de l'application.
 * Permet une gestion fine des erreurs (Achat interdit, Solde insuffisant, etc.).
 */
package fr.esiea.gamestore.exception;

/**
 * Exception personnalisée pour gérer les erreurs de lecture/écriture JSON.
 * Répond à l'exigence de robustesse du projet.
 */
public class StockageException extends Exception {

    /**
     * @param message Description de l'erreur de stockage.
     */
    public StockageException(String message) {
        super(message);
    }

    /**
     * Constructeur permettant de garder la trace de l'exception d'origine (ex: IOException).
     * @param message Description de l'erreur.
     * @param cause L'exception technique d'origine (la cause racine).
     */
    public StockageException(String message, Throwable cause) {
        super(message, cause);
    }
}