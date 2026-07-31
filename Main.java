import Israel.GenerateurRapport;
import Israel.GestionFlotte;
import Israel.KilometrageInvalideException;
import Israel.StatistiquesFlotte;
import Israel.VehiculeIndisponibleException;
import Youssef.CsvLoader;
import Youssef.Vehicule;

import java.io.IOException;
import java.util.List;

/**
 * Point d'entree - Gestion d'une flotte de vehicules (UA3 Projet 3).
 * Membres: Youssef (sidyouss116), Israel (2746640-blip)
 */
public class Main {
    public static void main(String[] args) {
        String cheminCsv = args.length > 0 ? args[0] : "data/vehicules.csv";
        System.out.println("=== UA3 Projet 3: Gestion d'une flotte de vehicules ===");
        System.out.println("Chargement: " + cheminCsv);

        try {
            CsvLoader loader = new CsvLoader();
            List<Vehicule> vehicules = loader.charger(cheminCsv);
            System.out.println("Vehicules charges avec succes: " + vehicules.size());

            GestionFlotte flotte = new GestionFlotte(vehicules);
            flotte.afficherFlotte();

            // Demonstration location / retour
            System.out.println("\n--- Demonstration location ---");
            try {
                double tarif = flotte.louer("V001", 3);
                System.out.printf("Location V001 (3 jours) -> %.2f $%n", tarif);
                flotte.retourner("V001", 250);
                System.out.println("Retour V001 (+250 km)");
            } catch (VehiculeIndisponibleException | KilometrageInvalideException e) {
                System.err.println("Erreur location: " + e.getMessage());
            }

            try {
                flotte.louer("V003", 2); // deja indisponible dans le CSV
            } catch (VehiculeIndisponibleException e) {
                System.out.println("Test indisponible OK: " + e.getMessage());
            }

            flotte.listerVehiculesAEntretenir();

            StatistiquesFlotte stats = new StatistiquesFlotte(
                    flotte.getVehicules(), flotte.getRevenuTotal());
            stats.afficher();

            GenerateurRapport rapport = new GenerateurRapport();
            rapport.genererTxt("rapports/rapport_flotte.txt", stats);
            rapport.genererCsv("rapports/rapport_flotte.csv", stats);
            System.out.println("Rapports generes dans le dossier rapports/");

        } catch (IOException e) {
            System.err.println("Erreur I/O: " + e.getMessage());
        }
    }
}
