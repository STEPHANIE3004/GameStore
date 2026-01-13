package fr.esiea.gamestore.model;

import java.util.*;

public class Utilisateur {
    private UUID id;
    private String pseudonyme;
    private String adresseMail;
    private String motDePasse;
    private LocalDate dateInscription;

    private List<Achat> historiqueAchats;
    private List<LibraryItem> bibliotheque;

    public Utilisateur (String pseudonyme, String adresseMail, String motDePasse) {
        this.id = UUID.randomUUID();
        this.pseudonyme = pseudonyme;
        this.adresseMail = adresseMail;
        this.motDePasse = motDePasse;
        this.dateInscription = LocalDateTime.now();
        this.historiqueAchats = new ArrayList<>();
        this.bibliotheque = new ArrayList<>();


    }

    public String getPseudonyme() {
        return pseudonyme;
    }

    public List<LibraryItem> getBibliotheque() {
        return bibliotheque;
    }

    //ajout
    public boolean verifierMotDePasse(String input) {
        return this.motDePasse.equals(input);
    }
}