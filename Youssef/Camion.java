package Youssef;

/** Vehicule de type camion - tarif majoré (+25 %). */
public class Camion extends Vehicule {
    private static final double COEFFICIENT = 1.25;

    public Camion(String immatriculation, String marque, String modele, int annee,
                  int kilometrage, double tarifBase, boolean disponible,
                  int nbLocations, int kmParcourusLocations, boolean besoinEntretien) {
        super(immatriculation, marque, modele, annee, kilometrage, tarifBase,
                disponible, nbLocations, kmParcourusLocations, besoinEntretien);
    }

    @Override
    public double calculerTarif(int nbJours) {
        return getTarifBase() * COEFFICIENT * nbJours;
    }

    @Override
    public String getType() {
        return "Camion";
    }
}
