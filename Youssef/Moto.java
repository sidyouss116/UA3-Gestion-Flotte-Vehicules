package Youssef;

/** Vehicule de type moto - tarif reduit (-15 %). */
public class Moto extends Vehicule {
    private static final double COEFFICIENT = 0.85;

    public Moto(String immatriculation, String marque, String modele, int annee,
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
        return "Moto";
    }
}
