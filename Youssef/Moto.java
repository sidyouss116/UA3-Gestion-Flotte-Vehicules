package Youssef;

// Moto: -15% sur le tarif de base
public class Moto extends Vehicule {
    public Moto(String immatriculation, String marque, String modele, int annee,
                int kilometrage, double tarifBase, boolean disponible,
                int nbLocations, int kmParcourusLocations, boolean besoinEntretien) {
        super(immatriculation, marque, modele, annee, kilometrage, tarifBase,
                disponible, nbLocations, kmParcourusLocations, besoinEntretien);
    }

    @Override
    public double calculerTarif(int nbJours) {
        return getTarifBase() * 0.85 * nbJours;
    }

    @Override
    public String getType() {
        return "Moto";
    }
}
