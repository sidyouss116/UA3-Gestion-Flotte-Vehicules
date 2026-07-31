package Israel;

import Youssef.Vehicule;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

// Genere les rapports txt et csv
public class GenerateurRapport {

    public void genererTxt(String chemin, StatistiquesFlotte stats) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(chemin));
        bw.write("RAPPORT FLOTTE");
        bw.newLine();
        bw.write("Revenu total: " + String.format("%.2f", stats.getRevenuTotal()) + " $");
        bw.newLine();
        bw.write("Km moyen: " + String.format("%.1f", stats.kilometrageMoyen()));
        bw.newLine();
        bw.write("Top vehicules:");
        bw.newLine();
        List<Vehicule> top = stats.vehiculesPlusUtilises(5);
        for (int i = 0; i < top.size(); i++) {
            bw.write(top.get(i).getImmatriculation() + " - " + top.get(i).getNbLocations() + " locations");
            bw.newLine();
        }
        bw.write("Entretien:");
        bw.newLine();
        List<Vehicule> entretien = stats.vehiculesAEntretenir();
        if (entretien.size() == 0) {
            bw.write("aucun");
            bw.newLine();
        } else {
            for (int i = 0; i < entretien.size(); i++) {
                bw.write(entretien.get(i).getImmatriculation());
                bw.newLine();
            }
        }
        bw.close();
    }

    public void genererCsv(String chemin, StatistiquesFlotte stats) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(chemin));
        bw.write("metrique;valeur");
        bw.newLine();
        bw.write("revenu_total;" + String.format("%.2f", stats.getRevenuTotal()));
        bw.newLine();
        bw.write("km_moyen;" + String.format("%.1f", stats.kilometrageMoyen()));
        bw.newLine();
        List<Vehicule> top = stats.vehiculesPlusUtilises(5);
        for (int i = 0; i < top.size(); i++) {
            bw.write("top_" + (i + 1) + ";" + top.get(i).getImmatriculation());
            bw.newLine();
        }
        List<Vehicule> entretien = stats.vehiculesAEntretenir();
        for (int i = 0; i < entretien.size(); i++) {
            bw.write("entretien;" + entretien.get(i).getImmatriculation());
            bw.newLine();
        }
        bw.close();
    }
}
