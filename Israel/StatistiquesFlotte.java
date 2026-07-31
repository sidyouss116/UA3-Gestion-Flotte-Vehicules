package Israel;

import Youssef.Vehicule;

import java.util.ArrayList;
import java.util.List;

// Stats sur la flotte
public class StatistiquesFlotte {
    private List<Vehicule> vehicules;
    private double revenuTotal;

    public StatistiquesFlotte(List<Vehicule> vehicules, double revenuTotal) {
        this.vehicules = vehicules;
        this.revenuTotal = revenuTotal;
    }

    public double getRevenuTotal() {
        return revenuTotal;
    }

    public double kilometrageMoyen() {
        if (vehicules.size() == 0) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < vehicules.size(); i++) {
            total = total + vehicules.get(i).getKilometrage();
        }
        return (double) total / vehicules.size();
    }

    // % de vehicules loues par type en ce moment
    public void afficherTauxUtilisation() {
        String[] types = {"Voiture", "Camion", "Moto"};
        for (int t = 0; t < types.length; t++) {
            int total = 0;
            int loues = 0;
            for (int i = 0; i < vehicules.size(); i++) {
                if (vehicules.get(i).getType().equals(types[t])) {
                    total++;
                    if (!vehicules.get(i).isDisponible()) {
                        loues++;
                    }
                }
            }
            if (total > 0) {
                double taux = (loues * 100.0) / total;
                System.out.println("  " + types[t] + ": " + String.format("%.1f", taux) + "%");
            }
        }
    }

    public List<Vehicule> vehiculesPlusUtilises(int n) {
        List<Vehicule> copie = new ArrayList<Vehicule>();
        for (int i = 0; i < vehicules.size(); i++) {
            copie.add(vehicules.get(i));
        }
        // tri simple par nb locations (decroissant)
        for (int i = 0; i < copie.size() - 1; i++) {
            for (int j = i + 1; j < copie.size(); j++) {
                if (copie.get(j).getNbLocations() > copie.get(i).getNbLocations()) {
                    Vehicule tmp = copie.get(i);
                    copie.set(i, copie.get(j));
                    copie.set(j, tmp);
                }
            }
        }
        List<Vehicule> top = new ArrayList<Vehicule>();
        for (int i = 0; i < n && i < copie.size(); i++) {
            top.add(copie.get(i));
        }
        return top;
    }

    public List<Vehicule> vehiculesAEntretenir() {
        List<Vehicule> liste = new ArrayList<Vehicule>();
        for (int i = 0; i < vehicules.size(); i++) {
            if (vehicules.get(i).isBesoinEntretien()) {
                liste.add(vehicules.get(i));
            }
        }
        return liste;
    }

    public void afficher() {
        System.out.println("===== STATISTIQUES =====");
        System.out.println("Revenu total: " + String.format("%.2f", revenuTotal) + " $");
        System.out.println("Km moyen: " + String.format("%.1f", kilometrageMoyen()));
        System.out.println("Taux dutilisation par type:");
        afficherTauxUtilisation();
        System.out.println("Top locations:");
        List<Vehicule> top = vehiculesPlusUtilises(5);
        for (int i = 0; i < top.size(); i++) {
            System.out.println("  " + top.get(i).getImmatriculation()
                    + " (" + top.get(i).getNbLocations() + ")");
        }
        System.out.println("A entretenir:");
        List<Vehicule> entretien = vehiculesAEntretenir();
        if (entretien.size() == 0) {
            System.out.println("  aucun");
        } else {
            for (int i = 0; i < entretien.size(); i++) {
                System.out.println("  " + entretien.get(i).getImmatriculation()
                        + " - " + entretien.get(i).getType());
            }
        }
        System.out.println("========================");
    }
}
