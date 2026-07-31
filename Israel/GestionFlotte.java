package Israel;

import Youssef.Louable;
import Youssef.Vehicule;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service central de gestion de la flotte (location, retour, entretien).
 * SOLID - SRP: orchestration des operations sur la flotte.
 */
public class GestionFlotte implements Louable, Entretenable {
    private final List<Vehicule> vehicules;
    private double revenuTotal;

    public GestionFlotte(List<Vehicule> vehicules) {
        this.vehicules = new ArrayList<>(vehicules);
        this.revenuTotal = 0.0;
    }

    public List<Vehicule> getVehicules() {
        return vehicules;
    }

    public double getRevenuTotal() {
        return revenuTotal;
    }

    private Optional<Vehicule> trouver(String immatriculation) {
        return vehicules.stream()
                .filter(v -> v.getImmatriculation().equalsIgnoreCase(immatriculation))
                .findFirst();
    }

    @Override
    public double louer(String immatriculation, int nbJours) throws VehiculeIndisponibleException {
        if (nbJours <= 0) {
            throw new VehiculeIndisponibleException("Nombre de jours invalide: " + nbJours);
        }
        Vehicule v = trouver(immatriculation)
                .orElseThrow(() -> new VehiculeIndisponibleException(
                        "Vehicule introuvable: " + immatriculation));
        if (!v.isDisponible() || v.isBesoinEntretien()) {
            throw new VehiculeIndisponibleException(
                    "Vehicule indisponible (loue ou en entretien): " + immatriculation);
        }
        double tarif = v.calculerTarif(nbJours);
        v.setDisponible(false);
        v.incrementerLocations();
        revenuTotal += tarif;
        return tarif;
    }

    @Override
    public void retourner(String immatriculation, int kmParcourus)
            throws VehiculeIndisponibleException, KilometrageInvalideException {
        if (kmParcourus < 0) {
            throw new KilometrageInvalideException("Kilometrage parcouru negatif: " + kmParcourus);
        }
        Vehicule v = trouver(immatriculation)
                .orElseThrow(() -> new VehiculeIndisponibleException(
                        "Vehicule introuvable: " + immatriculation));
        if (v.isDisponible()) {
            throw new VehiculeIndisponibleException(
                    "Ce vehicule n'est pas actuellement en location: " + immatriculation);
        }
        v.setKilometrage(v.getKilometrage() + kmParcourus);
        v.ajouterKmLocations(kmParcourus);
        v.setDisponible(true);
        // Entretien obligatoire tous les 10000 km de location cumules
        if (v.getKmParcourusLocations() > 0 && v.getKmParcourusLocations() % 10000 < kmParcourus) {
            v.setBesoinEntretien(true);
        }
        if (v.getKilometrage() >= 100000) {
            v.setBesoinEntretien(true);
        }
    }

    @Override
    public void signalerEntretien(String immatriculation) throws DonneeInvalideException {
        Vehicule v = trouver(immatriculation)
                .orElseThrow(() -> new DonneeInvalideException("Vehicule introuvable: " + immatriculation));
        v.setBesoinEntretien(true);
        v.setDisponible(false);
        System.out.println("Entretien signale pour " + immatriculation);
    }

    @Override
    public void terminerEntretien(String immatriculation) throws DonneeInvalideException {
        Vehicule v = trouver(immatriculation)
                .orElseThrow(() -> new DonneeInvalideException("Vehicule introuvable: " + immatriculation));
        v.setBesoinEntretien(false);
        v.setDisponible(true);
        System.out.println("Entretien termine pour " + immatriculation);
    }

    @Override
    public void listerVehiculesAEntretenir() {
        System.out.println("--- Vehicules necessitant un entretien ---");
        vehicules.stream()
                .filter(Vehicule::isBesoinEntretien)
                .forEach(v -> System.out.println("  * " + v));
    }

    public void afficherFlotte() {
        System.out.println("--- Flotte (" + vehicules.size() + " vehicules) ---");
        for (Vehicule v : vehicules) {
            System.out.println("  " + v);
        }
    }
}
