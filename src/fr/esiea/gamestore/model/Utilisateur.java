package fr.esiea.gamestore.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Utilisateur {
    private UUID id;
    private String pseudo;
    private String email;
    private String motDePasse;
    private LocalDateTime dateInscription;
    private List<Achat> historiqueAchats;
    private List<LibraryItem> bibliotheque;
    private double soldePortefeuille;

    public Utilisateur() {
        this.historiqueAchats = new ArrayList<>();
        this.bibliotheque = new ArrayList<>();
    }

    public Utilisateur(String pseudo, String email, String motDePasse) {
        this.id = UUID.randomUUID();
        this.pseudo = pseudo;
        this.email = email;
        this.motDePasse = motDePasse;
        this.dateInscription = LocalDateTime.now();
        this.historiqueAchats = new ArrayList<>();
        this.bibliotheque = new ArrayList<>();
        this.soldePortefeuille = 0.0;
    }

    public void ajouterAchat(Achat achat) {
        this.historiqueAchats.add(achat);
        if (!possedeJeu(achat.getJeu())) {
            this.bibliotheque.add(new LibraryItem(achat.getJeu()));
        }
    }

    public boolean possedeJeu(Jeu jeu) {
        for (LibraryItem item : bibliotheque) {
            if (item.getJeu().getTitre().equalsIgnoreCase(jeu.getTitre())) {
                return true;
            }
        }
        return false;
    }

    // --- NOUVELLE MÉTHODE POUR LE REMBOURSEMENT ---
    public void retirerJeu(Jeu jeu) {
        // Supprime le jeu de la bibliothèque
        this.bibliotheque.removeIf(item -> item.getJeu().getTitre().equalsIgnoreCase(jeu.getTitre()));
        // On peut aussi choisir de marquer l'achat comme "remboursé" dans l'historique si besoin
    }

    // --- GETTERS ET SETTERS ---
    public String getPseudo() { return pseudo; }
    public void setPseudo(String pseudo) { this.pseudo = pseudo; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public List<LibraryItem> getBibliotheque() { return bibliotheque; }
    public void setBibliotheque(List<LibraryItem> bibliotheque) { this.bibliotheque = bibliotheque; }

    public List<Achat> getHistoriqueAchats() { return historiqueAchats; }
    public void setHistoriqueAchats(List<Achat> historiqueAchats) { this.historiqueAchats = historiqueAchats; }

    public double getSoldePortefeuille() { return soldePortefeuille; }
    public void setSoldePortefeuille(double soldePortefeuille) { this.soldePortefeuille = soldePortefeuille; }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public LocalDateTime getDateInscription() { return dateInscription; }
    public void setDateInscription(LocalDateTime dateInscription) { this.dateInscription = dateInscription; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Utilisateur that = (Utilisateur) o;
        return Objects.equals(email, that.email);
    }

    @Override
    public int hashCode() { return Objects.hash(email); }
}