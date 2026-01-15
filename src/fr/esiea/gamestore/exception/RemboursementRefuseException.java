/**
 * Regroupe toutes les exceptions personnalisées de l'application.
 * Permet une gestion fine des erreurs (Achat interdit, Solde insuffisant, etc.).
 */
package fr.esiea.gamestore.exception;

/**
 * Exception levée lorsqu'une demande de remboursement est rejetée.
 * <p>
 * Généralement levée si l'utilisateur a dépassé le temps de jeu maximum autorisé (2h).
 * </p>
 */
public class RemboursementRefuseException extends ApplicationException {

    /**
     * @param message L'explication du refus (ex: "Temps de jeu > 2h").
     */
    public RemboursementRefuseException(String message) {
        super(message);
    }
}