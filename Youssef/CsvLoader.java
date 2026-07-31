package Youssef;

import Israel.DonneeInvalideException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Lecture du fichier CSV des vehicules
public class CsvLoader {

    public List<Vehicule> charger(String cheminFichier) throws IOException {
        List<Vehicule> vehicules = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(cheminFichier));
        String ligne = br.readLine(); // skip header
        int numeroLigne = 1;

        while ((ligne = br.readLine()) != null) {
            numeroLigne++;
            if (ligne.trim().isEmpty()) {
                continue;
            }
            try {
                vehicules.add(parserLigne(ligne, numeroLigne));
            } catch (DonneeInvalideException e) {
                System.out.println("Ligne " + numeroLigne + " ignoree: " + e.getMessage());
            }
        }
        br.close();
        return vehicules;
    }

    private Vehicule parserLigne(String ligne, int numeroLigne) throws DonneeInvalideException {
        String[] parts = ligne.split(";");
        if (parts.length < 11) {
            throw new DonneeInvalideException("Pas assez de colonnes a la ligne " + numeroLigne);
        }

        String immatriculation = parts[0].trim();
        String type = parts[1].trim();
        String marque = parts[2].trim();
        String modele = parts[3].trim();

        if (immatriculation.equals("") || type.equals("") || marque.equals("") || modele.equals("")) {
            throw new DonneeInvalideException("Champ vide dans: " + ligne);
        }

        int annee;
        int kilometrage;
        double tarifBase;
        try {
            annee = Integer.parseInt(parts[4].trim());
            kilometrage = Integer.parseInt(parts[5].trim());
            tarifBase = Double.parseDouble(parts[6].trim());
        } catch (NumberFormatException e) {
            throw new DonneeInvalideException("Nombre invalide dans: " + ligne);
        }

        if (kilometrage < 0) {
            throw new DonneeInvalideException("Kilometrage negatif");
        }
        if (tarifBase < 0) {
            throw new DonneeInvalideException("Tarif negatif");
        }
        if (annee < 1980 || annee > 2030) {
            throw new DonneeInvalideException("Annee invalide: " + annee);
        }

        boolean disponible = Boolean.parseBoolean(parts[7].trim());
        int nbLocations = Integer.parseInt(parts[8].trim());
        int kmParcourus = Integer.parseInt(parts[9].trim());
        boolean besoinEntretien = Boolean.parseBoolean(parts[10].trim());

        if (type.equalsIgnoreCase("Voiture")) {
            return new Voiture(immatriculation, marque, modele, annee, kilometrage,
                    tarifBase, disponible, nbLocations, kmParcourus, besoinEntretien);
        } else if (type.equalsIgnoreCase("Camion")) {
            return new Camion(immatriculation, marque, modele, annee, kilometrage,
                    tarifBase, disponible, nbLocations, kmParcourus, besoinEntretien);
        } else if (type.equalsIgnoreCase("Moto")) {
            return new Moto(immatriculation, marque, modele, annee, kilometrage,
                    tarifBase, disponible, nbLocations, kmParcourus, besoinEntretien);
        } else {
            throw new DonneeInvalideException("Type inconnu: " + type);
        }
    }
}
