package fr.esiea.gamestore.exception;

/**
 * Exception levée lorsqu'une recherche de jeu (par titre ou identifiant) échoue.
 * Signifie que le jeu demandé n'existe pas dans le catalogue actuel.
 */
public class JeuIntrouvableException extends ApplicationException {
    /**
     * @param message Le nom du jeu ou l'ID qui n'a pas été trouvé.
     */
    public JeuIntrouvableException(String message) {
        super(message);
    }
}