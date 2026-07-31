package Youssef;

import Israel.DonneeInvalideException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Charge les vehicules depuis un fichier CSV.
 * SOLID - SRP: uniquement lecture/validation du CSV.
 */
public class CsvLoader {

    public List<Vehicule> charger(String cheminFichier) throws IOException {
        List<Vehicule> vehicules = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(cheminFichier))) {
            String ligne = br.readLine(); // en-tete
            int numeroLigne = 1;
            while ((ligne = br.readLine()) != null) {
                numeroLigne++;
                if (ligne.trim().isEmpty()) {
                    continue;
                }
                try {
                    vehicules.add(parserLigne(ligne, numeroLigne));
                } catch (DonneeInvalideException e) {
                    System.err.println("[ERREUR CSV ligne " + numeroLigne + "] " + e.getMessage());
                }
            }
        }
        return vehicules;
    }

    private Vehicule parserLigne(String ligne, int numeroLigne) throws DonneeInvalideException {
        String[] parts = ligne.split(";", -1);
        if (parts.length < 11) {
            throw new DonneeInvalideException("Colonnes manquantes (ligne " + numeroLigne + ")");
        }

        String immatriculation = parts[0].trim();
        String type = parts[1].trim();
        String marque = parts[2].trim();
        String modele = parts[3].trim();

        if (immatriculation.isEmpty() || type.isEmpty() || marque.isEmpty() || modele.isEmpty()) {
            throw new DonneeInvalideException("Champ obligatoire vide: " + ligne);
        }

        int annee;
        int kilometrage;
        double tarifBase;
        try {
            annee = Integer.parseInt(parts[4].trim());
            kilometrage = Integer.parseInt(parts[5].trim());
            tarifBase = Double.parseDouble(parts[6].trim());
        } catch (NumberFormatException e) {
            throw new DonneeInvalideException("Format numerique invalide: " + ligne);
        }

        if (kilometrage < 0) {
            throw new DonneeInvalideException("Kilometrage negatif: " + kilometrage);
        }
        if (tarifBase < 0) {
            throw new DonneeInvalideException("Tarif negatif: " + tarifBase);
        }
        if (annee < 1980 || annee > 2030) {
            throw new DonneeInvalideException("Annee invalide: " + annee);
        }

        boolean disponible = Boolean.parseBoolean(parts[7].trim());
        int nbLocations = Integer.parseInt(parts[8].trim());
        int kmParcourus = Integer.parseInt(parts[9].trim());
        boolean besoinEntretien = Boolean.parseBoolean(parts[10].trim());

        return switch (type.toLowerCase()) {
            case "voiture" -> new Voiture(immatriculation, marque, modele, annee, kilometrage,
                    tarifBase, disponible, nbLocations, kmParcourus, besoinEntretien);
            case "camion" -> new Camion(immatriculation, marque, modele, annee, kilometrage,
                    tarifBase, disponible, nbLocations, kmParcourus, besoinEntretien);
            case "moto" -> new Moto(immatriculation, marque, modele, annee, kilometrage,
                    tarifBase, disponible, nbLocations, kmParcourus, besoinEntretien);
            default -> throw new DonneeInvalideException("Type de vehicule inconnu: " + type);
        };
    }
}
