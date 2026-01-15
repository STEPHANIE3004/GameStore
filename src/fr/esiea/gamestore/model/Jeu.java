/**
 * Contient les classes de données (POJO) représentant les entités du jeu.
 * <p>
 * Inclut les Jeux, les Utilisateurs, les Achats et les éléments de bibliothèque.
 * </p>
 */
package fr.esiea.gamestore.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;


// 1. Indique qu'on va ajouter une propriété "type" dans le JSON pour reconnaitre la classe
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "typeJeu"
)
// 2. Liste les liens entre le nom "string" et la classe Java
@JsonSubTypes({
        @JsonSubTypes.Type(value = JeuSolo.class, name = "SOLO"),
        @JsonSubTypes.Type(value = JeuMulti.class, name = "MULTI"),
        @JsonSubTypes.Type(value = JeuAbonnement.class, name = "ABONNEMENT"),
        @JsonSubTypes.Type(value = JeuIndependant.class, name = "INDEPENDANT")
})

/**
 * Classe abstraite représentant un jeu vidéo générique du catalogue.
 * <p>
 * Cette classe définit les attributs communs à tous les jeux (titre, studio, genre, prix, date de sortie)
 * et impose un contrat pour l'affichage des détails via la méthode {@link #afficherDetails()}.
 * Elle sert de base pour le polymorphisme (JeuSolo, JeuMulti, etc.).
 * </p>
 */
public abstract class Jeu implements Serializable {
    private UUID id;
    private String titre;
    private String studio;
    private String genre;
    private LocalDate dateSortie;
    private double prix;

    public Jeu() {
    }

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
    /**
     * @return L'identifiant unique du jeu (UUID).
     */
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
        return Objects.equals(id, jeu.id) && Objects.equals(titre, jeu.titre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id,titre);
    }
}