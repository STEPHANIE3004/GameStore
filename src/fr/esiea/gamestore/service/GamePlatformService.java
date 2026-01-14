package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.*;

import java.util.*;
import java.util.logging.Logger;

public class GamePlatformService {
    private static final Logger LOGGER = Logger.getLogger(GamePlatformService.class.getName());
    private final AppData appData;
    private Utilisateur utilisateurConnecte;

    public GamePlatformService() {
        this.appData = new AppData();
        this.utilisateurConnecte = null;
    }

    public GamePlatformService(AppData appData) {
        this.appData = appData;
        this.utilisateurConnecte = null;
    }

    public void inscrire(String pseudo, String email, String motDePasse) {
        boolean existe = appData.getUtilisateurs().stream().anyMatch(u -> u.getPseudo().equalsIgnoreCase(pseudo));

        if (existe) {
            LOGGER.warning("Inscription échouée : Pseudo '" + pseudo + "'déjà pris.");
            throw new RuntimeException("Ce pseudo est déjà utilisé");
        }

        Utilisateur nouv = new Utilisateur(pseudo, email, motDePasse);
        appData.getUtilisateurs().add(nouv);
        LOGGER.info("Nouvel utilisateur inscrit : " + pseudo);
        this.utilisateurConnecte = nouv;
    }

    public void connecter(String pseudo, String motDePasse) {
        Optional<Utilisateur> userOpt = appData.getUtilisateurs().stream().filter(u -> u.getPseudo().equalsIgnoreCase(pseudo)).findFirst();

        if (userOpt.isPresent() && userOpt.get().getMotDePasse().equals(motDePasse)) {
            this.utilisateurConnecte = userOpt.get();
            LOGGER.info("Connexion réusssie : " + pseudo);
        }
        else {
            LOGGER.warning("Echec connexion pour : " + pseudo);
            throw new RuntimeException("Identifiant ou mot de passe incorrect.");
        }
    }

    public void deconnecter() {
        if (this.utilisateurConnecte != null) {
            LOGGER.info("Déconnexion de : " + this.utilisateurConnecte.getPseudo());
            this.utilisateurConnecte = null;
        }
    }

    public boolean estConnecte() {
        return this.utilisateurConnecte != null;
    }

    public Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }

    public void acheterJeu(Jeu jeu, double montant) {
        verifierConnexion();

        if (utilisateurConnecte.possedeJeu(jeu)) {
            LOGGER.warning("Achat refusé : jeu déjà possédé (" +jeu.getTitre() + ")");
            throw new RuntimeException("Vous possédez déjà ce jeu !");
        }

        Achat nouvelAchat = new Achat(jeu, montant);
        utilisateurConnecte.ajouterAchat(nouvelAchat);
        LOGGER.info("Achat validé pour " + utilisateurConnecte.getPseudo() + " : " + jeu.getTitre());
    }

    public void mettreAJourProgression(Jeu jeu, int progression, float heuresAjoutees) {
        verifierConnexion();

        Optional<LibraryItem> itemOpt = utilisateurConnecte.getBibliotheque().stream().filter(item -> item.getJeu().getTitre().equalsIgnoreCase(jeu.getTitre())).findFirst();

        if (itemOpt.isPresent()) {
            LibraryItem item = itemOpt.get();
            item.setProgression(progression);
            item.ajouterTempsJeu(heuresAjoutees);
            LOGGER.info("Progression sauvée : " + progression + "% sur " + jeu.getTitre());
        }
        else {
            throw new RuntimeException("Erreur : Jeu non trouvé dans la bibliothèque.");
        }

    }

    public void verifierConnexion() {
        if (this.utilisateurConnecte == null) {
            throw new RuntimeException("Action impossibe : Aucun utilisateur connecté.");
        }
    }
}