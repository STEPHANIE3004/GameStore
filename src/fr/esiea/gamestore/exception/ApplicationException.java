/**
 * Regroupe toutes les exceptions personnalisées de l'application.
 * Permet une gestion fine des erreurs (Achat interdit, Solde insuffisant, etc.).
 */
package fr.esiea.gamestore.exception;

/**
 * Exception générique de base pour toute l'application GameStore.
 * <p>
 * Toutes les exceptions "métier" (Achat, Connexion, etc.) héritent de cette classe.
 * Cela permet d'attraper toutes les erreurs spécifiques au jeu dans un seul bloc catch.
 * </p>
 */
public class ApplicationException extends Exception {

    /**
     * Construit une nouvelle exception avec un message détaillé.
     * @param message Le message expliquant l'erreur.
     */
    public ApplicationException(String message) {
        super(message);
    }
}