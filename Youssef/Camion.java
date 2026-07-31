package Youssef;

// Camion: +25% sur le tarif de base
public class Camion extends Vehicule {
    public Camion(String immatriculation, String marque, String modele, int annee,
                  int kilometrage, double tarifBase, boolean disponible,
                  int nbLocations, int kmParcourusLocations, boolean besoinEntretien) {
        super(immatriculation, marque, modele, annee, kilometrage, tarifBase,
                disponible, nbLocations, kmParcourusLocations, besoinEntretien);
    }

    @Override
    public double calculerTarif(int nbJours) {
        return getTarifBase() * 1.25 * nbJours;
    }

    @Override
    public String getType() {
        return "Camion";
    }
}
