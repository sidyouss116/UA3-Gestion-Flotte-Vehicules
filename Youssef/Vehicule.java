package Youssef;

// Classe abstraite pour tous les vehicules de la flotte
public abstract class Vehicule {
    private final String immatriculation;
    private String marque;
    private String modele;
    private int annee;
    private int kilometrage;
    private double tarifBase;
    private boolean disponible;
    private int nbLocations;
    private int kmParcourusLocations;
    private boolean besoinEntretien;

    public Vehicule(String immatriculation, String marque, String modele, int annee,
                    int kilometrage, double tarifBase, boolean disponible,
                    int nbLocations, int kmParcourusLocations, boolean besoinEntretien) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.kilometrage = kilometrage;
        this.tarifBase = tarifBase;
        this.disponible = disponible;
        this.nbLocations = nbLocations;
        this.kmParcourusLocations = kmParcourusLocations;
        this.besoinEntretien = besoinEntretien;
    }

    // Chaque type calcule son tarif differemment
    public abstract double calculerTarif(int nbJours);

    public abstract String getType();

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getAnnee() {
        return annee;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        this.kilometrage = kilometrage;
    }

    public double getTarifBase() {
        return tarifBase;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getNbLocations() {
        return nbLocations;
    }

    public void incrementerLocations() {
        this.nbLocations++;
    }

    public int getKmParcourusLocations() {
        return kmParcourusLocations;
    }

    public void ajouterKmLocations(int km) {
        this.kmParcourusLocations += km;
    }

    public boolean isBesoinEntretien() {
        return besoinEntretien;
    }

    public void setBesoinEntretien(boolean besoinEntretien) {
        this.besoinEntretien = besoinEntretien;
    }

    @Override
    public String toString() {
        return getType() + " [" + immatriculation + "] " + marque + " " + modele
                + " (" + annee + ") km=" + kilometrage
                + " dispo=" + disponible
                + " locations=" + nbLocations;
    }
}
