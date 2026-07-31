package Israel;

import Youssef.Vehicule;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/** Generation de rapports CSV/TXT. */
public class GenerateurRapport {

    public void genererTxt(String chemin, StatistiquesFlotte stats) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(chemin))) {
            bw.write("RAPPORT FLOTTE DE VEHICULES");
            bw.newLine();
            bw.write("===========================");
            bw.newLine();
            bw.write(String.format("Revenu total: %.2f $%n", stats.getRevenuTotal()));
            bw.write(String.format("Kilometrage moyen: %.1f km%n", stats.kilometrageMoyen()));
            bw.newLine();
            bw.write("Taux d'utilisation par type:");
            bw.newLine();
            for (Map.Entry<String, Double> e : stats.tauxUtilisationParType().entrySet()) {
                bw.write(String.format("  %s: %.1f%%%n", e.getKey(), e.getValue()));
            }
            bw.newLine();
            bw.write("Vehicules les plus utilises:");
            bw.newLine();
            for (Vehicule v : stats.vehiculesPlusUtilises(5)) {
                bw.write("  " + v.getImmatriculation() + " - " + v.getNbLocations() + " locations");
                bw.newLine();
            }
            bw.newLine();
            bw.write("Vehicules a entretenir:");
            bw.newLine();
            List<Vehicule> entretien = stats.vehiculesAEntretenir();
            if (entretien.isEmpty()) {
                bw.write("  (aucun)");
                bw.newLine();
            } else {
                for (Vehicule v : entretien) {
                    bw.write("  " + v.getImmatriculation() + " (" + v.getType() + ")");
                    bw.newLine();
                }
            }
        }
    }

    public void genererCsv(String chemin, StatistiquesFlotte stats) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(chemin))) {
            bw.write("metrique;valeur");
            bw.newLine();
            bw.write(String.format("revenu_total;%.2f%n", stats.getRevenuTotal()));
            bw.write(String.format("kilometrage_moyen;%.1f%n", stats.kilometrageMoyen()));
            for (Map.Entry<String, Double> e : stats.tauxUtilisationParType().entrySet()) {
                bw.write(String.format("taux_utilisation_%s;%.1f%n", e.getKey(), e.getValue()));
            }
            int rang = 1;
            for (Vehicule v : stats.vehiculesPlusUtilises(5)) {
                bw.write(String.format("top_%d;%s (%d locations)%n",
                        rang++, v.getImmatriculation(), v.getNbLocations()));
            }
            for (Vehicule v : stats.vehiculesAEntretenir()) {
                bw.write("entretien;" + v.getImmatriculation());
                bw.newLine();
            }
        }
    }
}
