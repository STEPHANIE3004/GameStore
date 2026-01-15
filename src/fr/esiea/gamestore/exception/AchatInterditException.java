/**
 * Regroupe toutes les exceptions personnalisées de l'application.
 * Permet une gestion fine des erreurs (Achat interdit, Solde insuffisant, etc.).
 */
package fr.esiea.gamestore.exception;

/**
 * Exception levée lorsqu'un achat ne peut pas être finalisé pour une raison administrative.
 * <p>
 * Exemple : L'utilisateur possède déjà le jeu qu'il essaie d'acheter.
 * </p>
 */
public class AchatInterditException extends ApplicationException {
    /**
     * @param message La raison du refus d'achat.
     */
    public AchatInterditException(String message) {
        super(message);
    }
}