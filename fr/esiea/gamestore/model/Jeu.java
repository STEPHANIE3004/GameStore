package fr.esiea.gamestore.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

public abstract class Jeu implements Serializable {
    private final UUID id;
    private String titre;
    private String studioDeveloppement;
    private String genre;
    private LocalDate dateSortie;
    private Double prix;

    public Jeu (String titre, String studioDeveloppement, String genre, LocalDate dateSortie, Double prix) {
        this.id = UUID.randomUUID();
        this.titre = titre;
        this.studioDeveloppement = studioDeveloppement;
        this.genre = genre;
        this.dateSortie = dateSortie;
        this.prix = prix;
    }

    public abstract void afficherDetails();

    public UUID getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getStudioDeveloppement() {
        return studioDeveloppement;
    }

    public String getGenre() {
        return genre;
    }

    public LocalDate getDateSortie() {
        return dateSortie;
    }

    public Double getPrix() {
        return prix;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Jeu jeu = (Jeu) obj;
        return Objects.equals(id, jeu.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}