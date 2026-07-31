package Youssef;

import Israel.KilometrageInvalideException;
import Israel.VehiculeIndisponibleException;

// Interface pour louer et retourner un vehicule
public interface Louable {
    double louer(String immatriculation, int nbJours) throws VehiculeIndisponibleException;

    void retourner(String immatriculation, int kmParcourus)
            throws VehiculeIndisponibleException, KilometrageInvalideException;
}
