/**
 * Regroupe toutes les exceptions personnalisées de l'application.
 * Permet une gestion fine des erreurs (Achat interdit, Solde insuffisant, etc.).
 */
package fr.esiea.gamestore.exception;

/**
 * Exception levée lors de l'inscription d'un nouvel utilisateur.
 * Indique que l'adresse email fournie est déjà associée à un compte existant.
 */
public class UtilisateurDejaExistantException extends ApplicationException {

    /**
     * @param message Message d'erreur (ex: "Email déjà pris").
     */
    public UtilisateurDejaExistantException(String message) {
        super(message);
    }
}