import Israel.GenerateurRapport;
import Israel.GestionFlotte;
import Israel.KilometrageInvalideException;
import Israel.StatistiquesFlotte;
import Israel.VehiculeIndisponibleException;
import Youssef.CsvLoader;
import Youssef.Vehicule;

import java.io.IOException;
import java.util.List;

// Programme principal - flotte de vehicules
// Youssef + Israel
public class Main {
    public static void main(String[] args) {
        String cheminCsv = "data/vehicules.csv";
        if (args.length > 0) {
            cheminCsv = args[0];
        }

        System.out.println("Gestion flotte de vehicules");
        System.out.println("Fichier: " + cheminCsv);

        try {
            CsvLoader loader = new CsvLoader();
            List<Vehicule> vehicules = loader.charger(cheminCsv);
            System.out.println("Nb vehicules charges: " + vehicules.size());

            GestionFlotte flotte = new GestionFlotte(vehicules);
            flotte.afficherFlotte();

            // test location
            System.out.println();
            System.out.println("--- test location ---");
            try {
                double tarif = flotte.louer("V001", 3);
                System.out.println("Location V001 3 jours = " + tarif + " $");
                flotte.retourner("V001", 250);
                System.out.println("Retour V001 ok");
            } catch (VehiculeIndisponibleException e) {
                System.out.println("Erreur: " + e.getMessage());
            } catch (KilometrageInvalideException e) {
                System.out.println("Erreur km: " + e.getMessage());
            }

            // test vehicule deja loue
            try {
                flotte.louer("V003", 2);
            } catch (VehiculeIndisponibleException e) {
                System.out.println("Attendu (pas dispo): " + e.getMessage());
            }

            flotte.listerVehiculesAEntretenir();

            StatistiquesFlotte stats = new StatistiquesFlotte(
                    flotte.getVehicules(), flotte.getRevenuTotal());
            stats.afficher();

            GenerateurRapport rapport = new GenerateurRapport();
            rapport.genererTxt("rapports/rapport_flotte.txt", stats);
            rapport.genererCsv("rapports/rapport_flotte.csv", stats);
            System.out.println("Rapports crees dans rapports/");

        } catch (IOException e) {
            System.out.println("Erreur fichier: " + e.getMessage());
        }
    }
}
