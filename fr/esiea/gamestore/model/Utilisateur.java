package fr.esiea.gamestore.model;

import java.time.LocalDate;     // Ajouté
import java.time.LocalDateTime; // Ajouté
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Utilisateur {
    private UUID id;
    private String pseudo;
    private String email;
    private String motDePasse;
    private LocalDateTime dateInscription; // Type corrigé

    private List<Achat> historiqueAchats;
    private List<LibraryItem> bibliotheque;

    public Utilisateur(String pseudo, String email, String motDePasse) {
        this.id = UUID.randomUUID();
        this.pseudo = pseudo;
        this.email = email;
        this.motDePasse = motDePasse;
        this.dateInscription = LocalDateTime.now();
        this.historiqueAchats = new ArrayList<>();
        this.bibliotheque = new ArrayList<>();
    }

    public void ajouterAchat(Achat achat) {
        this.historiqueAchats.add(achat);
        this.bibliotheque.add(new LibraryItem(achat.getJeu()));
    }

    public boolean possedeJeu(Jeu jeu) {
        for (LibraryItem item : bibliotheque) {
            if (item.getJeu().equals(jeu)) return true;
        }
        return false;
    }

    public String getPseudo() { return pseudo; }
    public List<Achat> getHistoriqueAchats() { return historiqueAchats; }
    public List<LibraryItem> getBibliotheque() { return bibliotheque; }
}