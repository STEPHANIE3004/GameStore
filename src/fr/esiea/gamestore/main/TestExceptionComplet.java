package fr.esiea.gamestore.main;

import fr.esiea.gamestore.model.*;
import fr.esiea.gamestore.exception.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TestExceptionComplet {

    // Simule une "base de données" en mémoire
    static List<Utilisateur> baseUtilisateurs = new ArrayList<>();
    static List<Jeu> catalogue = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== TEST COMPLET DES EXCEPTIONS UML ===\n");

        // Préparation
        Utilisateur existingUser = new Utilisateur("Ancien", "pris@test.com", "1234");
        baseUtilisateurs.add(existingUser);

        Jeu jeu1 = new JeuSolo("Minecraft", "Mojang", "Survie", LocalDate.now(), 20.0, 999, false);
        catalogue.add(jeu1);

        // --- TEST 1 : UtilisateurDejaExistant ---
        try {
            System.out.print("1. Tentative d'inscription doublon : ");
            inscrire("Nouveau", "pris@test.com", "pass");
        } catch (UtilisateurDejaExistantException e) {
            System.out.println("✅ OK (" + e.getMessage() + ")");
        } catch (Exception e) { e.printStackTrace(); }

        // --- TEST 2 : AuthentificationException ---
        try {
            System.out.print("2. Tentative login mauvais mdp : ");
            authentifier("pris@test.com", "mauvaisPass");
        } catch (AuthentificationException e) {
            System.out.println("✅ OK (" + e.getMessage() + ")");
        } catch (Exception e) { e.printStackTrace(); }

        // --- TEST 3 : JeuIntrouvableException ---
        try {
            System.out.print("3. Recherche jeu inconnu : ");
            rechercherJeu("GTA 6");
        } catch (JeuIntrouvableException e) {
            System.out.println("✅ OK (" + e.getMessage() + ")");
        } catch (Exception e) { e.printStackTrace(); }

        // --- TEST 4 : RemboursementRefuseException ---
        try {
            System.out.print("4. Demande remboursement abusif : ");
            // On simule un joueur qui a joué 10 heures
            Utilisateur joueur = new Utilisateur("Tricheur", "t@t.com", "123");
            LibraryItem item = new LibraryItem(jeu1);
            item.ajouterTempsJeu(10.0f); // 10 heures de jeu

            demanderRemboursement(item);

        } catch (RemboursementRefuseException e) {
            System.out.println("✅ OK (" + e.getMessage() + ")");
        } catch (Exception e) { e.printStackTrace(); }
    }
    // --- MÉTHODES SIMULÉES (MOCK) ---

    public static void inscrire(String pseudo, String email, String mdp) throws UtilisateurDejaExistantException {
        for (Utilisateur u : baseUtilisateurs) {
            if (u.getEmail().equals(email)) {
                throw new UtilisateurDejaExistantException("Cet email est déjà utilisé !");
            }
        }
        System.out.println("Inscription réussie.");
    }

    public static void authentifier(String email, String mdp) throws AuthentificationException {
        // Simulation simple
        if (!mdp.equals("1234")) { // On imagine que le bon mdp est 1234
            throw new AuthentificationException("Mot de passe incorrect.");
        }
    }

    public static void rechercherJeu(String titre) throws JeuIntrouvableException {
        for (Jeu j : catalogue) {
            if (j.getTitre().equalsIgnoreCase(titre)) return;
        }
        throw new JeuIntrouvableException("Le jeu '" + titre + "' n'existe pas dans le catalogue.");
    }

    public static void demanderRemboursement(LibraryItem item) throws RemboursementRefuseException {
        // Règle métier : Pas de remboursement si > 2 heures de jeu
        if (item.getTempsJeu() > 2.0) {
            throw new RemboursementRefuseException("Remboursement impossible : Vous avez joué " + item.getTempsJeu() + "h (Max 2h).");
        }
        System.out.println("Remboursement accepté.");
    }
}
