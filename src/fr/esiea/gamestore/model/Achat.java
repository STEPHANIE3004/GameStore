package fr.esiea.gamestore.model;

import java.time.LocalDateTime;
import java.util.*;

public class Achat {
    private UUID idTransaction;
    private Double prix;
    private LocalDateTime dateAchat;
    private Jeu jeu;

    public Achat() {
    }

    public Achat(Jeu jeu, Double prix) {
        this.idTransaction = UUID.randomUUID();
        this.prix = prix;
        this.dateAchat = LocalDateTime.now();
        this.jeu = jeu;
    }

    public Jeu getJeu() {
        return jeu;
    }

    public Double getPrixPaye() {
        return prix; // Retourne le prix stocké au moment de la transaction
    }

    public Double getPrix() {
        return prix;
    }

    public LocalDateTime getDateAchat() {
        return dateAchat;
    }
}
