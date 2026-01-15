/**
 * Contient la logique métier et les services de l'application.
 * <p>
 * C'est ici que sont gérés les achats, les calculs de prix et les règles de remboursement.
 * </p>
 */
package fr.esiea.gamestore.service;

import fr.esiea.gamestore.model.*;
import fr.esiea.gamestore.storage.JsonStorage;
import fr.esiea.gamestore.exception.*;
import fr.esiea.gamestore.logging.AppLogger;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

import java.io.FileWriter;
import java.io.IOException;
import fr.esiea.gamestore.model.LibraryItem;

import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import fr.esiea.gamestore.model.LibraryItem;

/**
 * Service central de l'application (Façade).
 * <p>
 * Cette classe orchestre toutes les opérations métier :
 * inscription, connexion, recherche dans le catalogue, achat et remboursement.
 * Elle fait le lien entre les données (Model) et l'interface (Main).
 * </p>
 */
public class GamePlatformService {
    private AppData data;
    private PolitiquePrix politiquePrix = new PrixSansPromotion();

    private PolitiqueRemboursement politiqueRemboursement = new PolitiqueRemboursementSimple();
    private static final Logger LOGGER = Logger.getLogger(GamePlatformService.class.getName());

    public GamePlatformService() {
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

    // --- 4. LOTERIE DE PROMOTION (DÉFI #1) ---
    public double[] genererPromotionAleatoire(Jeu jeu) {
        double random = Math.random();
        double pourcentage = 0.0;
        String raison = "";

        // Choix aléatoire de l'événement
        if (random < 0.15) {
            pourcentage = 0.70; raison = "🔥 BLACK FRIDAY";
        } else if (random < 0.40) {
            pourcentage = 0.50; raison = "❄️ SOLDES D'HIVER";
        } else if (random < 0.70) {
            pourcentage = 0.30; raison = "✨ PROMO NOUVEAUTÉ";
        }

        if (pourcentage > 0) {
            System.out.println("\n🎉 FÉLICITATIONS ! 🎉");
            System.out.println("Vous bénéficiez d'une promotion : " + raison);
            System.out.println("Réduction : -" + (int)(pourcentage * 100) + "%");
        } else {
            System.out.println("\nℹ️ Pas de promotion particulière aujourd'hui.");
        }

        double prixFinal = jeu.getPrix() * (1 - pourcentage);
        return new double[]{pourcentage, prixFinal};
    }

    // --- 4. BIS. FINALISER ACHAT ---
    public void finaliserAchat(Utilisateur utilisateur, Jeu jeu, double prixPaye) throws ApplicationException {
        // C. Vérifier solde
        if (utilisateur.getSoldePortefeuille() < prixPaye) {
            throw new PaiementRefuseException("Solde insuffisant (" + utilisateur.getSoldePortefeuille() + "€). Achat impossible !");
        }

        // D. Transaction
        utilisateur.setSoldePortefeuille(utilisateur.getSoldePortefeuille() - prixPaye);

        // On enregistre l'achat avec le prix réellement payé (Défi #2)
        utilisateur.ajouterAchat(new Achat(jeu, prixPaye));
        utilisateur.ajouterActivite("ACHAT : " + jeu.getTitre() + " (Payé : " + prixPaye + "€)");

        System.out.println("[SUCCÈS] Transaction terminée. Nouveau solde : " + utilisateur.getSoldePortefeuille() + "€");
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
        LibraryItem itemATrouver = null;

        // 1. On cherche le jeu dans la bibliothèque
        for (LibraryItem item : utilisateur.getBibliotheque()) {
            if (item.getJeu().getTitre().equalsIgnoreCase(titreJeu)) {
                itemATrouver = item;
                break;
            }
        }

        if (itemATrouver == null) {
            throw new JeuIntrouvableException("Vous ne possédez pas ce jeu, remboursement impossible.");
        }

        // 2. Vérification des conditions via la Politique
        Achat achatAssocie = utilisateur.getDernierAchatPourJeu(titreJeu);
        if (!politiqueRemboursement.peutRembourser(achatAssocie, LocalDateTime.now())) {
            throw new RemboursementRefuseException("Conditions de remboursement non respectées (Limite 2h / 14j).");
        }

        // Procédure de remboursement
        // On rend exactement la somme qui a été payée lors de l'achat (gère les promos passées)
        double montantRembourse = achatAssocie.getPrixPaye();

        // A. On rend l'argent
        utilisateur.setSoldePortefeuille(utilisateur.getSoldePortefeuille() + montantRembourse);

        // B. On retire le jeu de la bibliothèque
        utilisateur.retirerJeu(itemATrouver.getJeu());

        // C. On enregistre la trace
        utilisateur.ajouterActivite("REMBOURSEMENT : " + titreJeu + " (+ " + montantRembourse + "€)");

        sauvegarder();
        LOGGER.info("Remboursement effectué : " + titreJeu + " pour " + utilisateur.getPseudo());
    }

    /**
     * Génère un fichier HTML simple (sans CSS) de la bibliothèque.
     */
    public void genererRecapitulatifHTML(Utilisateur utilisateur) {
        String nomFichier = "export_" + utilisateur.getPseudo() + ".html";

        StringBuilder html = new StringBuilder();

        // 1. On précise l'encodage pour le navigateur
        html.append("<!DOCTYPE html>");
        html.append("<html><head><meta charset='UTF-8'></head><body>");

        html.append("<h1>Bibliothèque de ").append(utilisateur.getPseudo()).append("</h1>");

        if (utilisateur.getBibliotheque().isEmpty()) {
            html.append("<p>Aucun jeu possédé.</p>");
        } else {
            html.append("<table border='1' cellpadding='5' style='border-collapse: collapse;'>");

            html.append("<tr>");
            html.append("<th>Titre</th>");
            html.append("<th>Studio</th>");
            html.append("<th>Genre</th>");
            html.append("<th>Temps de jeu</th>");
            html.append("</tr>");

            for (LibraryItem item : utilisateur.getBibliotheque()) {
                html.append("<tr>");
                html.append("<td>").append(item.getJeu().getTitre()).append("</td>");
                html.append("<td>").append(item.getJeu().getStudio()).append("</td>");
                html.append("<td>").append(item.getJeu().getGenre()).append("</td>");
                html.append("<td>").append(item.getTempsJeu()).append(" h</td>");
                html.append("</tr>");
            }
            html.append("</table>");
        }

        html.append("</body></html>");

        // 2. On force l'écriture du fichier en UTF-8 côté Java
        try (PrintWriter writer = new PrintWriter(nomFichier, StandardCharsets.UTF_8)) {
            writer.write(html.toString());
            System.out.println("✅ Export réussi : " + nomFichier);
        } catch (Exception e) {
            System.err.println("❌ Erreur export : " + e.getMessage());
        }
    }
}
