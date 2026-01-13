package fr.esiea.gamestore.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public abstract class Jeu implements Serializable {
    private final UUID id;
    private String titre;
    private String studio;
    private String genre;
    private LocalDate dateSortie;
    private double prix;

    public Jeu(String titre, String studio, String genre, LocalDate dateSortie, double prix) {
        this.id = UUID.randomUUID();
        this.titre = titre;
        this.studio = studio;
        this.genre = genre;
        this.dateSortie = dateSortie;
        this.prix = prix;
    }

    public abstract void afficherDetails();

    // Getters
    public UUID getId() { return id; }
    public String getTitre() { return titre; }
    public String getStudio() { return studio; } // Correction de l'erreur "symbol variable studio"
    public String getGenre() { return genre; }
    public double getPrix() { return prix; }
    public LocalDate getDateSortie() { return dateSortie; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Jeu jeu = (Jeu) o;
        return Objects.equals(id, jeu.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}