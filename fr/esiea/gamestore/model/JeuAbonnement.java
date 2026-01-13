package fr.esiea.gamestore.model;

import java.time.LocalDate;

public class JeuAbonnement {
    private double fraisAbonnement;
    private String periodeFacturation;

    public JeuAbonnement(String titre, String studioDeveloppement, String genre, LocalDate dateSortie, double prix, double fraisAbonnement) {
        super(titre, studio, genre, dateSortie, prix);
        this.fraisAbonnement = fraisAbonnement;
        this.periodeFacturation = "Mensuel";
    }

    @Override
    public void afficherDetails() {
        System.out.println("[Abonnement] " + getTitre() + " - Coût " + fraisAbonnement + "euros/mois");
    }

    @Override
    public boolean connecterServeur() {
        return true;
    }

    @Override
    public int getPingMoyen() {
        return 25;
    }
}