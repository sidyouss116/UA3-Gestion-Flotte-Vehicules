package Youssef;

/** Vehicule de type voiture - tarif avec coefficient 1.0. */
public class Voiture extends Vehicule {
    public Voiture(String immatriculation, String marque, String modele, int annee,
                   int kilometrage, double tarifBase, boolean disponible,
                   int nbLocations, int kmParcourusLocations, boolean besoinEntretien) {
        super(immatriculation, marque, modele, annee, kilometrage, tarifBase,
                disponible, nbLocations, kmParcourusLocations, besoinEntretien);
    }

    @Override
    public double calculerTarif(int nbJours) {
        return getTarifBase() * nbJours;
    }

    @Override
    public String getType() {
        return "Voiture";
    }
}
