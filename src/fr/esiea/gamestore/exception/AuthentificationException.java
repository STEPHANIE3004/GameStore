/**
 * Regroupe toutes les exceptions personnalisées de l'application.
 * Permet une gestion fine des erreurs (Achat interdit, Solde insuffisant, etc.).
 */
package fr.esiea.gamestore.exception;

/**
 * Exception levée lors d'un échec de connexion.
 * <p>
 * Causes possibles : Email inconnu dans la base ou mot de passe incorrect.
 * </p>
 */
public class AuthentificationException extends ApplicationException {
    /**
     * @param message Le détail de l'erreur d'authentification.
     */
    public AuthentificationException(String message) {
        super(message);
    }
}