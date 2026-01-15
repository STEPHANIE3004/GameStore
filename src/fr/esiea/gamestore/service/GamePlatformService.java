package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.*;
import fr.esiea.gamestore.storage.JsonStorage;
import fr.esiea.gamestore.exception.*;
import fr.esiea.gamestore.logging.AppLogger;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

public class GamePlatformService {
    private AppData data;
    private static final Logger LOGGER = Logger.getLogger(GamePlatformService.class.getName());

    // --- AJOUT DES POLITIQUES (UML) ---
    private PolitiquePrix politiquePrix;
    private PolitiqueRemboursement politiqueRemboursement;

    public GamePlatformService() {
        // Initialisation des politiques par défaut
        this.politiquePrix = new PrixSansPromotion();
        this.politiqueRemboursement = new PolitiqueRemboursementSimple();

        try {
            this.data = JsonStorage.charger();
            LOGGER.info("Données chargées.");
        } catch (StockageException e) {
            LOGGER.warning("Aucune donnée trouvée, création d'une base vide.");
            this.data = new AppData();
            if(data.getCatalogue().isEmpty()) {
                data.getCatalogue().add(new JeuSolo("The Witcher 3", "CDPR", "RPG", LocalDate.now(), 30.0, 100, true));
                data.getCatalogue().add(new JeuMulti("Fortnite", "Epic", "Battle Royale", LocalDate.now(), 0.0, 100, true));
                data.getCatalogue().add(new JeuIndependant("Hollow Knight", "Team Cherry", "Metroidvania", LocalDate.now(), 15.0, "Team Cherry"));
                data.getCatalogue().add(new JeuAbonnement("World of Warcraft", "Blizzard", "MMO", LocalDate.now(), 49.99, 12.99));
            }
        }
    }

    // --- SETTERS POUR CHANGER DE POLITIQUE (Utile pour le Défi #1) ---
    public void setPolitiquePrix(PolitiquePrix politiquePrix) {
        this.politiquePrix = politiquePrix;
    }

    // --- SAUVEGARDE ---
    public void sauvegarder() {
        try {
            JsonStorage.sauvegarder(data);
        } catch (StockageException e) {
            System.err.println("Erreur sauvegarde : " + e.getMessage());
        }
    }

    // --- 1. INSCRIPTION (--c) ---
    public void inscription(String pseudo, String email, String mdp) throws UtilisateurDejaExistantException {
        for (Utilisateur u : data.getUtilisateurs()) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                throw new UtilisateurDejaExistantException("Cet email est déjà pris !");
            }
        }
        Utilisateur nouveau = new Utilisateur(pseudo, email, mdp);
        nouveau.setSoldePortefeuille(50.0);
        data.getUtilisateurs().add(nouveau);
        sauvegarder();
    }

    // --- 2. CONNEXION (--i) ---
    public Utilisateur connexion(String email, String mdp) throws AuthentificationException {
        for (Utilisateur u : data.getUtilisateurs()) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                if (u.getMotDePasse().equals(mdp)) {
                    return u;
                } else {
                    throw new AuthentificationException("Mot de passe incorrect.");
                }
            }
        }
        throw new AuthentificationException("Aucun compte avec cet email.");
    }

    // --- 3. CATALOGUE (--g) ---
    public List<Jeu> getCatalogue() {
        return data.getCatalogue();
    }

    // --- 4. ACHAT (--b) MODIFIÉ --- [cite: 29, 44]
    public void acheterJeu(Utilisateur utilisateur, String titreJeu) throws ApplicationException {
        Jeu jeuTrouve = null;
        for (Jeu j : data.getCatalogue()) {
            if (j.getTitre().equalsIgnoreCase(titreJeu)) {
                jeuTrouve = j;
                break;
            }
        }
        if (jeuTrouve == null) throw new JeuIntrouvableException("Jeu inconnu au catalogue.");
        if (utilisateur.possedeJeu(jeuTrouve)) throw new AchatInterditException("Vous avez déjà ce jeu !");

        // Utilisation de la politique de prix (Stratégie)
        double prixFinal = politiquePrix.calculerPrix(jeuTrouve, LocalDateTime.now());

        if (utilisateur.getSoldePortefeuille() < prixFinal) {
            throw new PaiementRefuseException("Solde insuffisant (" + utilisateur.getSoldePortefeuille() + "€).");
        }

        utilisateur.setSoldePortefeuille(utilisateur.getSoldePortefeuille() - prixFinal);

        // On crée l'achat avec le prix réellement payé
        Achat achat = new Achat(jeuTrouve, prixFinal);
        utilisateur.ajouterAchat(achat);

        sauvegarder();
    }

    // --- 5. PROGRESSION (--p) ---
    public void mettreAJourProgression(Utilisateur utilisateur, String titreJeu, int pourcentage) throws ApplicationException {
        for (LibraryItem item : utilisateur.getBibliotheque()) {
            if (item.getJeu().getTitre().equalsIgnoreCase(titreJeu)) {
                item.setProgression(pourcentage);
                sauvegarder();
                return;
            }
        }
        throw new JeuIntrouvableException("Vous ne possédez pas ce jeu.");
    }

    // --- 6. REMBOURSEMENT (Défi #2) MODIFIÉ --- [cite: 45]
    public void demanderRemboursement(Utilisateur utilisateur, String titreJeu) throws ApplicationException {
        Achat achatTrouve = null;

        // On cherche l'achat dans l'historique de l'utilisateur
        for (Achat a : utilisateur.getHistoriqueAchats()) {
            if (a.getJeu().getTitre().equalsIgnoreCase(titreJeu)) {
                achatTrouve = a;
                break;
            }
        }

        if (achatTrouve == null) {
            throw new JeuIntrouvableException("Aucun achat trouvé pour ce jeu.");
        }

        // Utilisation de la politique de remboursement (Stratégie)
        if (!politiqueRemboursement.peutRembourser(achatTrouve, LocalDateTime.now())) {
            throw new RemboursementRefuseException("Les conditions de remboursement ne sont pas remplies.");
        }

        // Procédure de remboursement
        utilisateur.setSoldePortefeuille(utilisateur.getSoldePortefeuille() + achatTrouve.getPrix());

        // Retrait de la bibliothèque
        utilisateur.retirerJeu(achatTrouve.getJeu());

        sauvegarder();
        LOGGER.info("Remboursement effectué : " + titreJeu + " pour " + utilisateur.getPseudo());
    }
}