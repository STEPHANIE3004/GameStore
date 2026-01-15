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

    private PolitiquePrix politiquePrix;
    private PolitiqueRemboursement politiqueRemboursement;

    public GamePlatformService() {
        this.politiquePrix = new PrixSansPromotion();
        this.politiqueRemboursement = new PolitiqueRemboursementSimple();
        // 1. On charge les données au démarrage
        try {
            this.data = JsonStorage.charger();
            LOGGER.info("Données chargées.");
        } catch (StockageException e) {
            LOGGER.warning("Aucune donnée trouvée, création d'une base vide.");
            this.data = new AppData();
            // Ajoutons quelques jeux par défaut si vide pour tester
            if(data.getCatalogue().isEmpty()) {
                // Jeu Solo
                data.getCatalogue().add(new JeuSolo("The Witcher 3", "CD Projekt", "RPG", LocalDate.of(2015, 5, 19), 29.99, 100, true));
                data.getCatalogue().add(new JeuSolo("God of War", "Santa Monica", "Action-Aventure", LocalDate.of(2018, 4, 20), 19.99, 30, true));

                // Jeu Multi
                data.getCatalogue().add(new JeuMulti("Fortnite", "Epic Games", "Battle Royale", LocalDate.of(2017, 7, 21), 0.00, 100, true));
                data.getCatalogue().add(new JeuMulti("Counter-Strike 2", "Valve", "FPS", LocalDate.of(2023, 9, 27), 0.00, 10, false));

                // Jeu Abonnement
                data.getCatalogue().add(new JeuAbonnement("World of Warcraft", "Blizzard", "MMO", LocalDate.of(2004, 11, 23), 39.99, 12.99));
                data.getCatalogue().add(new JeuAbonnement("Final Fantasy XIV", "Square Enix", "MMORPG", LocalDate.of(2010, 9, 30), 14.99, 10.99));

                // Jeu Indépendant
                data.getCatalogue().add(new JeuIndependant("Hollow Knight", "Team Cherry", "Metroidvania", LocalDate.of(2017, 2, 24), 14.99, "Team Cherry"));
                data.getCatalogue().add(new JeuIndependant("Celeste", "Maddy Makes", "Plateforme", LocalDate.of(2018, 1, 25), 19.99, "Indie Gem"));

                // On sauvegarde ces ajouts initiaux
                sauvegarder();
            }
        }
    }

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
        // Vérif doublon
        for (Utilisateur u : data.getUtilisateurs()) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                throw new UtilisateurDejaExistantException("Cet email est déjà pris !");
            }
        }
        Utilisateur nouveau = new Utilisateur(pseudo, email, mdp);
        // Cadeau de bienvenue : 50€
        nouveau.setSoldePortefeuille(50.0);
        data.getUtilisateurs().add(nouveau);
        sauvegarder();
    }

    // --- 2. CONNEXION (--i) ---
    public Utilisateur connexion(String email, String mdp) throws AuthentificationException {
        for (Utilisateur u : data.getUtilisateurs()) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                if (u.getMotDePasse().equals(mdp)) {
                    u.ajouterActivite("Connexion réussie");
                    return u; // Succès !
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

    // --- 4. ACHAT (--b) ---
    public void acheterJeu(Utilisateur utilisateur, String titreJeu) throws ApplicationException {
        // A. Trouver le jeu
        Jeu jeuTrouve = null;
        for (Jeu j : data.getCatalogue()) {
            if (j.getTitre().equalsIgnoreCase(titreJeu)) {
                jeuTrouve = j;
                break;
            }
        }
        if (jeuTrouve == null) throw new JeuIntrouvableException("Jeu inconnu au catalogue.");

        // B. Vérifier possession
        if (utilisateur.possedeJeu(jeuTrouve)) throw new AchatInterditException("Vous avez déjà ce jeu !");

        // Utilisation de la politique de prix (Stratégie)
        double prixFinal = politiquePrix.calculerPrix(jeuTrouve, LocalDateTime.now());

        // C. Vérifier solde
        if (utilisateur.getSoldePortefeuille() < jeuTrouve.getPrix()) {
            throw new PaiementRefuseException("Solde insuffisant (" + utilisateur.getSoldePortefeuille() + "€).");
        }

        // D. Transaction
        utilisateur.setSoldePortefeuille(utilisateur.getSoldePortefeuille() - jeuTrouve.getPrix());
        // On crée l'achat avec le prix réellement payé
        Achat achat = new Achat(jeuTrouve, prixFinal);
        utilisateur.ajouterAchat(achat);


        utilisateur.ajouterActivite("ACHAT : " + jeuTrouve.getTitre() + " (" + jeuTrouve.getPrix() + "€)");
        sauvegarder();
    }

    // --- 5. PROGRESSION (--p) ---
    public void mettreAJourProgression(Utilisateur utilisateur, String titreJeu, int pourcentage) throws ApplicationException {
        for (LibraryItem item : utilisateur.getBibliotheque()) {
            if (item.getJeu().getTitre().equalsIgnoreCase(titreJeu)) {
                item.setProgression(pourcentage);
                sauvegarder(); // Important de sauvegarder l'état
                return;
            }
        }
        throw new JeuIntrouvableException("Vous ne possédez pas ce jeu.");
    }

    // --- 6. REMBOURSEMENT (Défi #2) ---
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
