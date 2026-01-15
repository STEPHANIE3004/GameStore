/**
 * Contient les classes de données (POJO) représentant les entités du jeu.
 * <p>
 * Inclut les Jeux, les Utilisateurs, les Achats et les éléments de bibliothèque.
 * </p>
 */
package fr.esiea.gamestore.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.time.format.DateTimeFormatter;

/**
 * Représente un utilisateur enregistré sur la plateforme.
 * <p>
 * Contient les informations personnelles, le solde du portefeuille,
 * la bibliothèque de jeux achetés et l'historique d'activité.
 * </p>
 */
public class Utilisateur {
    private UUID id;
    private String pseudo;
    private String email;
    private String motDePasse;
    private LocalDateTime dateInscription;
    private List<String> journalActivite;

    private List<Achat> historiqueAchats;

    // On stocke bien des LibraryItem
    private List<LibraryItem> bibliotheque;

    private double soldePortefeuille;

    // 1. Constructeur vide (Pour Jackson)
    public Utilisateur() {
        // Initialisation des listes pour éviter les NullPointerException
        this.historiqueAchats = new ArrayList<>();
        this.bibliotheque = new ArrayList<>();
        this.journalActivite = new ArrayList<>();
    }

    // 2. Constructeur normal
    public Utilisateur(String pseudo, String email, String motDePasse) {
        this.id = UUID.randomUUID();
        this.pseudo = pseudo;
        this.email = email;
        this.motDePasse = motDePasse;
        this.dateInscription = LocalDateTime.now();
        this.historiqueAchats = new ArrayList<>();
        this.bibliotheque = new ArrayList<>();
        this.soldePortefeuille = 0.0;
        this.journalActivite = new ArrayList<>();
        ajouterActivite("Création du compte");
    }

    /**
     * Ajoute un jeu à la bibliothèque de l'utilisateur.
     * @param achat L'objet Achat contenant le jeu et le prix payé.
     */
    public void ajouterAchat(Achat achat) {
        this.historiqueAchats.add(achat);

        // On vérifie si on possède le jeu, sinon on crée un nouveau LibraryItem
        if (!possedeJeu(achat.getJeu())) {
            this.bibliotheque.add(new LibraryItem(achat.getJeu()));
        }
    }

    /**
     * Vérifie si l'utilisateur possède déjà un jeu spécifique.
     * @param jeu Le jeu à vérifier.
     * @return true si le jeu est dans la bibliothèque, sinon false.
     */
    public boolean possedeJeu(Jeu jeu) {
        // On parcourt des LibraryItem
        for (LibraryItem item : bibliotheque) {
            // On regarde le jeu à l'intérieur de l'item
            if (item.getJeu().getTitre().equalsIgnoreCase(jeu.getTitre())) {
                return true;
            }
        }
        return false;
    }

    public void ajouterActivite(String action) {
        String dateHeure = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        this.journalActivite.add("[" + dateHeure + "] " + action);
    }

    // --- GETTERS ET SETTERS ---

    public String getPseudo() {
        return pseudo;
    }
    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }
    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public List<LibraryItem> getBibliotheque() {
        return bibliotheque;
    }
    public void setBibliotheque(List<LibraryItem> bibliotheque) {
        this.bibliotheque = bibliotheque;
    }

    public List<Achat> getHistoriqueAchats() {
        return historiqueAchats;
    }

    public void setHistoriqueAchats(List<Achat> historiqueAchats) {
        this.historiqueAchats = historiqueAchats;
    }

    public double getSoldePortefeuille() {
        return soldePortefeuille;
    }

    public void setSoldePortefeuille(double soldePortefeuille) {
        this.soldePortefeuille = soldePortefeuille;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getDateInscription() { return dateInscription; }
    public void setDateInscription(LocalDateTime dateInscription) { this.dateInscription = dateInscription; }

    public List<String> getJournalActivite() { return journalActivite; }
    public void setJournalActivite(List<String> journalActivite) { this.journalActivite = journalActivite; }

    public Achat getDernierAchatPourJeu(String titreJeu) {
        for (int i = historiqueAchats.size() - 1; i >= 0; i--) {
            Achat a = historiqueAchats.get(i);
            if (a.getJeu().getTitre().equalsIgnoreCase(titreJeu)) {
                return a;
            }
        }
        return null;
    }

    public void retirerJeu(Jeu jeu) {
        // Supprime le jeu de la bibliothèque
        this.bibliotheque.removeIf(item -> item.getJeu().getTitre().equalsIgnoreCase(jeu.getTitre()));
        // On peut aussi choisir de marquer l'achat comme "remboursé" dans l'historique si besoin
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Utilisateur that = (Utilisateur) o;
        // Deux utilisateurs sont les mêmes s'ils ont le même email
        return Objects.equals(email, that.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}