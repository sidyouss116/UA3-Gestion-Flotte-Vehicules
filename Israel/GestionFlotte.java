package Israel;

import Youssef.Louable;
import Youssef.Vehicule;

import java.util.ArrayList;
import java.util.List;

// Gere la location, le retour et lentretien
public class GestionFlotte implements Louable, Entretenable {
    private List<Vehicule> vehicules;
    private double revenuTotal;

    public GestionFlotte(List<Vehicule> vehicules) {
        this.vehicules = new ArrayList<Vehicule>();
        for (int i = 0; i < vehicules.size(); i++) {
            this.vehicules.add(vehicules.get(i));
        }
        this.revenuTotal = 0;
    }

    public List<Vehicule> getVehicules() {
        return vehicules;
    }

    public double getRevenuTotal() {
        return revenuTotal;
    }

    private Vehicule trouver(String immatriculation) {
        for (int i = 0; i < vehicules.size(); i++) {
            if (vehicules.get(i).getImmatriculation().equalsIgnoreCase(immatriculation)) {
                return vehicules.get(i);
            }
        }
        return null;
    }

    @Override
    public double louer(String immatriculation, int nbJours) throws VehiculeIndisponibleException {
        if (nbJours <= 0) {
            throw new VehiculeIndisponibleException("nb jours invalide");
        }
        Vehicule v = trouver(immatriculation);
        if (v == null) {
            throw new VehiculeIndisponibleException("vehicule pas trouve: " + immatriculation);
        }
        if (!v.isDisponible() || v.isBesoinEntretien()) {
            throw new VehiculeIndisponibleException("vehicule pas dispo: " + immatriculation);
        }
        double tarif = v.calculerTarif(nbJours);
        v.setDisponible(false);
        v.incrementerLocations();
        revenuTotal = revenuTotal + tarif;
        return tarif;
    }

    @Override
    public void retourner(String immatriculation, int kmParcourus)
            throws VehiculeIndisponibleException, KilometrageInvalideException {
        if (kmParcourus < 0) {
            throw new KilometrageInvalideException("km negatif");
        }
        Vehicule v = trouver(immatriculation);
        if (v == null) {
            throw new VehiculeIndisponibleException("vehicule pas trouve: " + immatriculation);
        }
        if (v.isDisponible()) {
            throw new VehiculeIndisponibleException("ce vehicule nest pas en location");
        }
        v.setKilometrage(v.getKilometrage() + kmParcourus);
        v.ajouterKmLocations(kmParcourus);
        v.setDisponible(true);

        // si plus de 100000 km -> entretien
        if (v.getKilometrage() >= 100000) {
            v.setBesoinEntretien(true);
        }
    }

    @Override
    public void signalerEntretien(String immatriculation) throws DonneeInvalideException {
        Vehicule v = trouver(immatriculation);
        if (v == null) {
            throw new DonneeInvalideException("vehicule pas trouve: " + immatriculation);
        }
        v.setBesoinEntretien(true);
        v.setDisponible(false);
        System.out.println("Entretien signale: " + immatriculation);
    }

    @Override
    public void terminerEntretien(String immatriculation) throws DonneeInvalideException {
        Vehicule v = trouver(immatriculation);
        if (v == null) {
            throw new DonneeInvalideException("vehicule pas trouve: " + immatriculation);
        }
        v.setBesoinEntretien(false);
        v.setDisponible(true);
        System.out.println("Entretien termine: " + immatriculation);
    }

    @Override
    public void listerVehiculesAEntretenir() {
        System.out.println("--- a entretenir ---");
        for (int i = 0; i < vehicules.size(); i++) {
            if (vehicules.get(i).isBesoinEntretien()) {
                System.out.println(vehicules.get(i));
            }
        }
    }

    public void afficherFlotte() {
        System.out.println("--- flotte (" + vehicules.size() + ") ---");
        for (int i = 0; i < vehicules.size(); i++) {
            System.out.println(vehicules.get(i));
        }
    }
}
