package Israel;

import Youssef.Vehicule;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Calcul des statistiques de la flotte. SOLID - SRP: statistiques uniquement. */
public class StatistiquesFlotte {
    private final List<Vehicule> vehicules;
    private final double revenuTotal;

    public StatistiquesFlotte(List<Vehicule> vehicules, double revenuTotal) {
        this.vehicules = vehicules;
        this.revenuTotal = revenuTotal;
    }

    public double getRevenuTotal() {
        return revenuTotal;
    }

    public double kilometrageMoyen() {
        if (vehicules.isEmpty()) {
            return 0;
        }
        return vehicules.stream().mapToInt(Vehicule::getKilometrage).average().orElse(0);
    }

    public Map<String, Double> tauxUtilisationParType() {
        Map<String, Long> totalParType = vehicules.stream()
                .collect(Collectors.groupingBy(Vehicule::getType, Collectors.counting()));
        Map<String, Long> louesParType = vehicules.stream()
                .filter(v -> !v.isDisponible())
                .collect(Collectors.groupingBy(Vehicule::getType, Collectors.counting()));

        Map<String, Double> taux = new LinkedHashMap<>();
        for (Map.Entry<String, Long> e : totalParType.entrySet()) {
            long loues = louesParType.getOrDefault(e.getKey(), 0L);
            taux.put(e.getKey(), (loues * 100.0) / e.getValue());
        }
        return taux;
    }

    public List<Vehicule> vehiculesPlusUtilises(int n) {
        return vehicules.stream()
                .sorted(Comparator.comparingInt(Vehicule::getNbLocations).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Vehicule> vehiculesAEntretenir() {
        return vehicules.stream()
                .filter(Vehicule::isBesoinEntretien)
                .collect(Collectors.toList());
    }

    public void afficher() {
        System.out.println("========== STATISTIQUES FLOTTE ==========");
        System.out.printf("Revenu total genere : %.2f $%n", revenuTotal);
        System.out.printf("Kilometrage moyen   : %.1f km%n", kilometrageMoyen());
        System.out.println("Taux d'utilisation par type (vehicules actuellement loues) :");
        tauxUtilisationParType().forEach((type, t) ->
                System.out.printf("  - %s : %.1f%%%n", type, t));
        System.out.println("Top vehicules les plus utilises :");
        vehiculesPlusUtilises(5).forEach(v ->
                System.out.println("  * " + v.getImmatriculation() + " (" + v.getNbLocations() + " locations)"));
        System.out.println("Vehicules necessitant un entretien :");
        List<Vehicule> entretien = vehiculesAEntretenir();
        if (entretien.isEmpty()) {
            System.out.println("  (aucun)");
        } else {
            entretien.forEach(v -> System.out.println("  * " + v.getImmatriculation() + " - " + v.getType()));
        }
        System.out.println("=========================================");
    }
}
