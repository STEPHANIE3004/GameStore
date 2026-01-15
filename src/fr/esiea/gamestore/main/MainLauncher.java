/**
 * Point d'entrée de l'application.
 * Contient le Launcher principal (CLI) et les classes de tests manuels.
 */
package fr.esiea.gamestore;

import fr.esiea.gamestore.exception.*;
import fr.esiea.gamestore.logging.AppLogger;
import fr.esiea.gamestore.model.*;
import fr.esiea.gamestore.service.PromotionPourcentage;
import fr.esiea.gamestore.service.PrixSansPromotion;
import fr.esiea.gamestore.service.GamePlatformService;
import fr.esiea.gamestore.utils.CatalogueUtils;

import java.util.Scanner;

/**
 * Point d'entrée principal de l'application GameStore (Mode Console).
 * <p>
 * Cette classe contient la boucle principale (REPL) qui :
 * </p>
 * <ul>
 * <li>Lit les commandes utilisateur (--g, --b, etc.)</li>
 * <li>Appelle les méthodes du {@link fr.esiea.gamestore.service.GamePlatformService}</li>
 * <li>Affiche les résultats formatés dans la console</li>
 * </ul>
 */
public class MainLauncher {

    // Variable globale pour savoir qui est connecté
    private static Utilisateur utilisateurConnecte = null;

    public static void main(String[] args) {
        // Initialisation Logger et Service
        AppLogger.setup();
        GamePlatformService service = new GamePlatformService();
        Scanner scanner = new Scanner(System.in);

        boolean enCours = true;

        System.out.println("========================================");
        System.out.println("    BIENVENUE SUR LA PLATEFORME GAME    ");
        System.out.println("========================================");

        while (enCours) {
            // Petit indicateur visuel pour savoir si on est connecté
            if (utilisateurConnecte != null) {
                System.out.print("\n[" + utilisateurConnecte.getPseudo() + "] ");
            } else {
                System.out.print("\n[Visiteur] ");
            }

            System.out.print("Entrez une commande (--h pour l'aide) : ");
            String commande = scanner.nextLine().trim();

            try {
                switch (commande) {

                    // --- CREATION COMPTE ---
                    case "--c":
                        System.out.println("--- INSCRIPTION ---");
                        System.out.print("Pseudo : ");
                        String pseudo = scanner.nextLine();
                        System.out.print("Email : ");
                        String email = scanner.nextLine();
                        System.out.print("Mot de passe : ");
                        String mdp = scanner.nextLine();

                        service.inscription(pseudo, email, mdp);
                        System.out.println("✅ Compte créé avec succès ! Connectez-vous avec --i");
                        break;

                    // --- CONNEXION ---
                    case "--i":
                        System.out.println("--- CONNEXION ---");
                        System.out.print("Email : ");
                        String logEmail = scanner.nextLine();
                        System.out.print("Mot de passe : ");
                        String logMdp = scanner.nextLine();

                        utilisateurConnecte = service.connexion(logEmail, logMdp);
                        System.out.println("✅ Bonjour " + utilisateurConnecte.getPseudo() + " !");
                        break;

                    // --- CATALOGUE ---
                    case "--g":
                        System.out.println("\n========================================");
                        System.out.println("       CATALOGUE DES JEUX (Trié)        ");
                        System.out.println("========================================");

                        // 1. Tri par prix
                        CatalogueUtils<Jeu> trieur = new CatalogueUtils<>();
                        trieur.trierParPrix(service.getCatalogue());

                        for (Jeu j : service.getCatalogue()) {
                            // Détection du type pour affichage spécifique
                            String typeLabel = "JEU STANDARD";
                            String infoSup = "";

                            if (j instanceof JeuSolo) {
                                typeLabel = "SOLO";
                                infoSup = "Durée estimée : " + ((JeuSolo) j).getDureeVieEstimee() + "h";
                            } else if (j instanceof JeuMulti) {
                                typeLabel = "MULTIJOUEUR";
                                infoSup = "Joueurs max : " + ((JeuMulti) j).getNombreJoueursMax();
                            } else if (j instanceof JeuAbonnement) {
                                typeLabel = "ABONNEMENT";
                                infoSup = "Coût mensuel : " + ((JeuAbonnement) j).getFraisMensuels() + "€/mois";
                            } else if (j instanceof JeuIndependant) {
                                typeLabel = "INDÉPENDANT";
                                infoSup = "Badge : " + ((JeuIndependant) j).getBadgeDeveloppeur();
                            }

                            // --- AFFICHAGE DE LA FICHE ---
                            System.out.println("🎮 " + j.getTitre().toUpperCase() + "  [" + typeLabel + "]");
                            System.out.println("   ├─ Studio : " + j.getStudio() + " | Genre : " + j.getGenre());
                            System.out.println("   ├─ Prix   : " + (j.getPrix() == 0 ? "GRATUIT" : j.getPrix() + "€"));
                            System.out.println("   └─ Info   : " + infoSup);
                            System.out.println("----------------------------------------");
                        }
                        break;

                    // --- BIBLIOTHEQUE ---
                    case "--a":
                        verifierConnexion();
                        System.out.println("--- MA BIBLIOTHÈQUE ---");
                        if (utilisateurConnecte.getBibliotheque().isEmpty()) {
                            System.out.println("(Vide)");
                        } else {
                            for (LibraryItem item : utilisateurConnecte.getBibliotheque()) {
                                System.out.println("🎮 " + item.getJeu().getTitre() +
                                        " | Progression: " + item.getProgression() + "%");
                            }
                        }
                        break;

                    // --- ACHAT ---
                    case "--b":
                        verifierConnexion();
                        System.out.println("Solde actuel : " + utilisateurConnecte.getSoldePortefeuille() + "€");
                        System.out.print("Nom du jeu à acheter : ");
                        String jeuAchat = scanner.nextLine();

                        // Modification : Recherche du jeu pour lancer la loterie de promotion
                        Jeu jeuCible = null;
                        for (Jeu j : service.getCatalogue()) {
                            if (j.getTitre().equalsIgnoreCase(jeuAchat)) {
                                jeuCible = j;
                                break;
                            }
                        }

                        if (jeuCible == null) {
                            System.out.println("❌ Erreur : Le jeu '" + jeuAchat + "' n'existe pas dans le catalogue.");
                        } else {
                            // LOGIQUE DE LOTERIE (DÉFI #1)
                            double[] resultatsPromo = service.genererPromotionAleatoire(jeuCible);
                            double pourcentage = resultatsPromo[0];
                            double prixPromo = resultatsPromo[1];
                            double prixFinal = jeuCible.getPrix();

                            if (pourcentage > 0) {
                                System.out.println("💰 Prix après réduction : " + prixPromo + "€ (au lieu de " + jeuCible.getPrix() + "€)");
                                System.out.print("👉 Voulez-vous bénéficier de cette promotion ? (oui/non) : ");
                                String confirmation = scanner.nextLine().trim().toLowerCase();

                                if (confirmation.equals("oui") || confirmation.equals("o")) {
                                    prixFinal = prixPromo;
                                    System.out.println("✅ Promotion appliquée au panier !");
                                } else {
                                    System.out.println("⚠️ Vous avez choisi de payer le prix standard (" + prixFinal + "€).");
                                }
                            }

                            // 2. Simulation du paiement (Exigence du sujet)
                            System.out.println("\n--- PAIEMENT SÉCURISÉ ---");
                            System.out.print("Entrez votre numéro de Carte Bancaire (fictif) pour payer " + prixFinal + "€ : ");
                            String cb = scanner.nextLine();

                            if (cb.length() < 4) {
                                System.out.println("❌ Paiement refusé : Numéro de carte invalide.");
                            } else {
                                System.out.println("⏳ Vérification auprès de la banque...");
                                // On simule une petite attente
                                try { Thread.sleep(1000); } catch (InterruptedException e) {}

                                // Si le paiement "passe", on lance la finalisation avec le prix décidé
                                service.finaliserAchat(utilisateurConnecte, jeuCible, prixFinal);
                                System.out.println("✅ Paiement accepté & Achat confirmé !");
                            }
                        }
                        break;

                    // --- PROGRESSION (Nécessite connexion) ---
                    case "--p":
                        verifierConnexion();
                        System.out.print("Nom du jeu : ");
                        String jeuProg = scanner.nextLine();
                        System.out.print("Nouveau pourcentage (0-100) : ");
                        // Petite sécurité pour la saisie d'entier
                        try {
                            int purcent = Integer.parseInt(scanner.nextLine());
                            service.mettreAJourProgression(utilisateurConnecte, jeuProg, purcent);
                            System.out.println("✅ Progression sauvegardée.");
                        } catch (NumberFormatException e) {
                            System.out.println("❌ Erreur : Veuillez entrer un chiffre entier.");
                        }
                        break;

                    // --- REMBOURSEMENT (--r) ---
                    case "--r":
                        verifierConnexion();
                        System.out.println("--- DEMANDE DE REMBOURSEMENT ---");
                        System.out.println("Politique : Remboursement possible si < 2 heures de jeu.");
                        System.out.print("Nom du jeu à rembourser : ");
                        String jeuRembourse = scanner.nextLine();

                        service.demanderRemboursement(utilisateurConnecte, jeuRembourse);
                        System.out.println("✅ Remboursement accepté ! Votre solde a été crédité.");
                        break;


                        // --- HISTORIQUE D'ACTIVITÉ (Défi #3) ---
                    case "--trace":
                        verifierConnexion();
                        System.out.println("=== HISTORIQUE D'ACTIVITÉ DE " + utilisateurConnecte.getPseudo().toUpperCase() + " ===");
                        if (utilisateurConnecte.getJournalActivite().isEmpty()) {
                            System.out.println("Aucune activité enregistrée.");
                        } else {
                            for (String ligne : utilisateurConnecte.getJournalActivite()) {
                                System.out.println(ligne);
                            }
                        }
                        System.out.println("==============================================");
                        break;

                    // --- EXPORT HTML (1 Point) ---
                    case "--export":
                        verifierConnexion(); // On doit être connecté pour exporter SA bibliothèque
                        service.genererRecapitulatifHTML(utilisateurConnecte);
                        break;

                    // --- AIDE ---
                    case "--h":
                        afficherAide();
                        break;

                    // --- EXIT ---
                    case "--exit":
                        System.out.println("Sauvegarde et fermeture; à la prochaine...");
                        service.sauvegarder();
                        enCours = false;
                        break;

                    default:
                        System.out.println("❌ Commande inconnue. Tapez --h pour l'aide.");
                }

            } catch (ApplicationException e) {
                // C'est ici qu'on capture TOUTES tes exceptions (PaiementRefuse, AchatInterdit...)
                System.out.println("⛔ ERREUR : " + e.getMessage());
            } catch (Exception e) {
                System.out.println("🛑 Erreur inattendue : " + e.getMessage());
                e.printStackTrace();
            }
        }
        scanner.close();
    }

    // Petite méthode utilitaire pour bloquer l'accès si pas connecté
    private static void verifierConnexion() throws ApplicationException {
        if (utilisateurConnecte == null) {
            throw new AuthentificationException("Vous devez être connecté (--i) pour faire ça !");
        }
    }

    private static void afficherAide() {
        System.out.println("--- COMMANDES ---");
        System.out.println(" --c : Inscription (Création compte)");
        System.out.println(" --i : Connexion (Identification)");
        System.out.println(" --g : Voir le Catalogue (Games)");
        System.out.println(" --a : Voir ma Bibliothèque (Assets)");
        System.out.println(" --b : Acheter un jeu (Buy)");
        System.out.println(" --p : Mettre à jour Progression");
        System.out.println(" --r : Demander un remboursement (Refund)");
        System.out.println(" --export : Exporter ma bibliothèque en HTML");
        System.out.println(" --trace : Voir l'historique complet (Achats, Connexion, Remboursement)");
        System.out.println(" --exit : Quitter");
    }
}