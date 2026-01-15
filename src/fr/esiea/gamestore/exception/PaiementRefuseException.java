/**
 * Regroupe toutes les exceptions personnalisées de l'application.
 * Permet une gestion fine des erreurs (Achat interdit, Solde insuffisant, etc.).
 */
package fr.esiea.gamestore.exception;

/**
 * Exception levée lors de la transaction financière.
 * <p>
 * Causes principales : Solde du portefeuille insuffisant ou numéro de carte invalide.
 * </p>
 */
public class PaiementRefuseException extends ApplicationException {

    /**
     * @param message La raison du refus (ex: "Solde insuffisant").
     */
    public PaiementRefuseException(String message) {
        super(message);
    }
}